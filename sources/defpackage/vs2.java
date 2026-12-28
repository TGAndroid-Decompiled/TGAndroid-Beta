package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.view.Surface;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class vs2 implements jtf, j55 {
    public final Object a;
    public final Object b;
    public Object c;

    public vs2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new sm4((byte) 15);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new wka(Shader.TileMode.REPEAT);
                this.c = new float[4];
                return;
            case 3:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
        }
    }

    @Override
    public final void E0() {
        ((qaf) this.a).f(new rg3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        dvh.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((sm4) this.a).R(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                vs2 vs2Var = vs2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) vs2Var.c;
                CancellationToken cancellationToken2 = cancellationToken;
                boolean isCancellationRequested = cancellationToken2.isCancellationRequested();
                CancellationTokenSource cancellationTokenSource2 = cancellationTokenSource;
                try {
                    if (isCancellationRequested) {
                        cancellationTokenSource2.cancel();
                        return;
                    }
                    try {
                        if (!atomicBoolean.get()) {
                            vs2Var.h();
                            atomicBoolean.set(true);
                        }
                        if (cancellationToken2.isCancellationRequested()) {
                            cancellationTokenSource2.cancel();
                            return;
                        }
                        Object call = callable2.call();
                        if (cancellationToken2.isCancellationRequested()) {
                            cancellationTokenSource2.cancel();
                        } else {
                            taskCompletionSource2.setResult(call);
                        }
                    } catch (RuntimeException e) {
                        throw new zm7("Internal error has occurred when executing ML Kit tasks", e);
                    }
                } catch (Exception e2) {
                    if (cancellationToken2.isCancellationRequested()) {
                        cancellationTokenSource2.cancel();
                    } else {
                        taskCompletionSource2.setException(e2);
                    }
                }
            }
        }, new Executor() {
            @Override
            public final void execute(Runnable runnable) {
                try {
                    executor.execute(runnable);
                } catch (RuntimeException e) {
                    if (cancellationToken.isCancellationRequested()) {
                        cancellationTokenSource.cancel();
                    } else {
                        taskCompletionSource.setException(e);
                    }
                    throw e;
                }
            }
        });
        return taskCompletionSource.getTask();
    }

    public final void b(Canvas canvas, Bitmap bitmap, xsf xsfVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(xsfVar.a);
        RectF rectF = xsfVar.b;
        float f = xsfVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - xsfVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - xsfVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - xsfVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - xsfVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + xsfVar.f, (floor2 * height) + xsfVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, xsf xsfVar) {
        int i = xsfVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(zs2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(xsfVar.a);
        }
        canvas.drawRect(xsfVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            rg3 rg3Var = (rg3) this.c;
            if (rg3Var != null) {
                ((qaf) this.a).g(rg3Var);
            }
        }
    }

    public Surface f() {
        throw new UnsupportedOperationException();
    }

    public int g() {
        return 0;
    }

    public abstract void h();

    public void i(Bitmap bitmap, jw4 jw4Var, jv2 jv2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(jw4 jw4Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(rg3 rg3Var) {
        synchronized (this.b) {
            this.c = rg3Var;
        }
    }

    public void p(up7 up7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(mf3 mf3Var);

    public final boolean r(Bitmap bitmap, xsf xsfVar) {
        wka wkaVar = (wka) this.b;
        boolean c = wkaVar.c(bitmap);
        wkaVar.d.setLocalMatrix(xsfVar.d);
        Matrix matrix = xsfVar.d;
        float[] fArr = (float[]) this.c;
        wka.d(matrix, fArr);
        boolean z = false;
        if (wka.a(fArr[0]) && wka.a(fArr[1])) {
            z = true;
        }
        wkaVar.b(z);
        return c;
    }

    public void s() {
        ((qaf) this.a).f(new rg3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        dvh.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((sm4) this.a).R(new zx4(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    public void I(m55 m55Var) {
    }

    public void n(jw4 jw4Var, boolean z) {
    }

    public vs2(qaf qafVar) {
        this.a = qafVar;
        this.b = new Object();
    }
}
