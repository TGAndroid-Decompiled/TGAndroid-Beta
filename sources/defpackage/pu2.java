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
public abstract class pu2 implements chd, i85 {
    public final Object a;
    public final Object b;
    public Object c;

    public pu2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new pp4((byte) 14);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new yta(Shader.TileMode.REPEAT);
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
    public final void O0() {
        ((pyc) this.a).f(new ri3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        mif.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((pp4) this.a).I(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                pu2 pu2Var = pu2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) pu2Var.c;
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
                            pu2Var.h();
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
                        throw new us7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, qgd qgdVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(qgdVar.a);
        RectF rectF = qgdVar.b;
        float f = qgdVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - qgdVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - qgdVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - qgdVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - qgdVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + qgdVar.f, (floor2 * height) + qgdVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, qgd qgdVar) {
        int i = qgdVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(tu2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(qgdVar.a);
        }
        canvas.drawRect(qgdVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            ri3 ri3Var = (ri3) this.c;
            if (ri3Var != null) {
                ((pyc) this.a).g(ri3Var);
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

    public void i(Bitmap bitmap, kz4 kz4Var, gx2 gx2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(kz4 kz4Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(ri3 ri3Var) {
        synchronized (this.b) {
            this.c = ri3Var;
        }
    }

    public void p(rv7 rv7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(lh3 lh3Var);

    public final boolean r(Bitmap bitmap, qgd qgdVar) {
        yta ytaVar = (yta) this.b;
        boolean c = ytaVar.c(bitmap);
        ytaVar.d.setLocalMatrix(qgdVar.d);
        Matrix matrix = qgdVar.d;
        float[] fArr = (float[]) this.c;
        yta.d(matrix, fArr);
        boolean z = false;
        if (yta.a(fArr[0]) && yta.a(fArr[1])) {
            z = true;
        }
        ytaVar.b(z);
        return c;
    }

    public void s() {
        ((pyc) this.a).f(new ri3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        mif.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((pp4) this.a).I(new a15(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    public void g0(l85 l85Var) {
    }

    public void n(kz4 kz4Var, boolean z) {
    }

    public pu2(pyc pycVar) {
        this.a = pycVar;
        this.b = new Object();
    }
}
