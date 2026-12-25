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
public abstract class qv2 implements iid, p95 {
    public final Object a;
    public final Object b;
    public Object c;

    public qv2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new tq4((byte) 13);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new oua(Shader.TileMode.REPEAT);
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
    public final void T0() {
        ((ozc) this.a).f(new tj3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        rjf.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((tq4) this.a).J(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                qv2 qv2Var = qv2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) qv2Var.c;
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
                            qv2Var.h();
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
                        throw new st7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, vhd vhdVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(vhdVar.a);
        RectF rectF = vhdVar.b;
        float f = vhdVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - vhdVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - vhdVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - vhdVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - vhdVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + vhdVar.f, (floor2 * height) + vhdVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, vhd vhdVar) {
        int i = vhdVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(uv2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(vhdVar.a);
        }
        canvas.drawRect(vhdVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            tj3 tj3Var = (tj3) this.c;
            if (tj3Var != null) {
                ((ozc) this.a).g(tj3Var);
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

    public void i(Bitmap bitmap, n05 n05Var, hy2 hy2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(n05 n05Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(tj3 tj3Var) {
        synchronized (this.b) {
            this.c = tj3Var;
        }
    }

    public void p(ow7 ow7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(oi3 oi3Var);

    public final boolean r(Bitmap bitmap, vhd vhdVar) {
        oua ouaVar = (oua) this.b;
        boolean c = ouaVar.c(bitmap);
        ouaVar.d.setLocalMatrix(vhdVar.d);
        Matrix matrix = vhdVar.d;
        float[] fArr = (float[]) this.c;
        oua.d(matrix, fArr);
        boolean z = false;
        if (oua.a(fArr[0]) && oua.a(fArr[1])) {
            z = true;
        }
        ouaVar.b(z);
        return c;
    }

    public void s() {
        ((ozc) this.a).f(new tj3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        rjf.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((tq4) this.a).J(new d25(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    public void Y(s95 s95Var) {
    }

    public void n(n05 n05Var, boolean z) {
    }

    public qv2(ozc ozcVar) {
        this.a = ozcVar;
        this.b = new Object();
    }
}
