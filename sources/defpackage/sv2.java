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
public abstract class sv2 implements rjd, r95 {
    public final Object a;
    public final Object b;
    public Object c;

    public sv2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new vq4((byte) 13);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new ova(Shader.TileMode.REPEAT);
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
    public final void U0() {
        ((a1d) this.a).f(new vj3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        zkf.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((vq4) this.a).J(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                sv2 sv2Var = sv2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) sv2Var.c;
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
                            sv2Var.h();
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
                        throw new gu7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, fjd fjdVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(fjdVar.a);
        RectF rectF = fjdVar.b;
        float f = fjdVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - fjdVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - fjdVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - fjdVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - fjdVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + fjdVar.f, (floor2 * height) + fjdVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, fjd fjdVar) {
        int i = fjdVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(wv2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(fjdVar.a);
        }
        canvas.drawRect(fjdVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            vj3 vj3Var = (vj3) this.c;
            if (vj3Var != null) {
                ((a1d) this.a).g(vj3Var);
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

    public void i(Bitmap bitmap, p05 p05Var, jy2 jy2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(p05 p05Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(vj3 vj3Var) {
        synchronized (this.b) {
            this.c = vj3Var;
        }
    }

    public void p(cx7 cx7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(qi3 qi3Var);

    public final boolean r(Bitmap bitmap, fjd fjdVar) {
        ova ovaVar = (ova) this.b;
        boolean c = ovaVar.c(bitmap);
        ovaVar.d.setLocalMatrix(fjdVar.d);
        Matrix matrix = fjdVar.d;
        float[] fArr = (float[]) this.c;
        ova.d(matrix, fArr);
        boolean z = false;
        if (ova.a(fArr[0]) && ova.a(fArr[1])) {
            z = true;
        }
        ovaVar.b(z);
        return c;
    }

    public void s() {
        ((a1d) this.a).f(new vj3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        zkf.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((vq4) this.a).J(new f25(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    public void Z(u95 u95Var) {
    }

    public void n(p05 p05Var, boolean z) {
    }

    public sv2(a1d a1dVar) {
        this.a = a1dVar;
        this.b = new Object();
    }
}
