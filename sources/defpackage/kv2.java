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
public abstract class kv2 implements y2f, l95 {
    public final Object a;
    public final Object b;
    public Object c;

    public kv2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new mq4((byte) 13);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new gva(Shader.TileMode.REPEAT);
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
    public final void N0() {
        ((fke) this.a).f(new mj3(this, (byte) 3), true);
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        g4h.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((mq4) this.a).J(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                kv2 kv2Var = kv2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) kv2Var.c;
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
                            kv2Var.h();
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
                        throw new cu7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, m2f m2fVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(m2fVar.a);
        RectF rectF = m2fVar.b;
        float f = m2fVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - m2fVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - m2fVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - m2fVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - m2fVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + m2fVar.f, (floor2 * height) + m2fVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, m2f m2fVar) {
        int i = m2fVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(ov2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(m2fVar.a);
        }
        canvas.drawRect(m2fVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            mj3 mj3Var = (mj3) this.c;
            if (mj3Var != null) {
                ((fke) this.a).g(mj3Var);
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

    public void i(Bitmap bitmap, j05 j05Var, by2 by2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(j05 j05Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(mj3 mj3Var) {
        synchronized (this.b) {
            this.c = mj3Var;
        }
    }

    public void p(yw7 yw7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(hi3 hi3Var);

    public final boolean r(Bitmap bitmap, m2f m2fVar) {
        gva gvaVar = (gva) this.b;
        boolean c = gvaVar.c(bitmap);
        gvaVar.d.setLocalMatrix(m2fVar.d);
        Matrix matrix = m2fVar.d;
        float[] fArr = (float[]) this.c;
        gva.d(matrix, fArr);
        boolean z = false;
        if (gva.a(fArr[0]) && gva.a(fArr[1])) {
            z = true;
        }
        gvaVar.b(z);
        return c;
    }

    public void s() {
        ((fke) this.a).f(new mj3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        g4h.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((mq4) this.a).J(new z15(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    public void M(o95 o95Var) {
    }

    public void n(j05 j05Var, boolean z) {
    }

    public kv2(fke fkeVar) {
        this.a = fkeVar;
        this.b = new Object();
    }
}
