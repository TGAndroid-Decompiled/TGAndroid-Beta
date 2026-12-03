package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import com.google.android.gms.tasks.CancellationToken;
import com.google.android.gms.tasks.CancellationTokenSource;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
public abstract class ps2 implements e2d {
    public final Object a;
    public final Object b;
    public final Object c;

    public ps2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new pk4((byte) 13);
                return;
            case 2:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
            default:
                this.a = new Paint(2);
                this.b = new cia(Shader.TileMode.REPEAT);
                this.c = new float[4];
                return;
        }
    }

    public final Task a(final Executor executor, final Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        u2f.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((pk4) this.a).L(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                ps2 ps2Var = ps2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) ps2Var.c;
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
                            ps2Var.d();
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
                        throw new pk7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, s1d s1dVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(s1dVar.a);
        RectF rectF = s1dVar.b;
        float f = s1dVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - s1dVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - s1dVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - s1dVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - s1dVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + s1dVar.f, (floor2 * height) + s1dVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, s1d s1dVar) {
        int i = s1dVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(ts2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(s1dVar.a);
        }
        canvas.drawRect(s1dVar.b, paint);
    }

    public abstract void d();

    public abstract void e();

    public final boolean f(Bitmap bitmap, s1d s1dVar) {
        cia ciaVar = (cia) this.b;
        boolean c = ciaVar.c(bitmap);
        ciaVar.d.setLocalMatrix(s1dVar.d);
        Matrix matrix = s1dVar.d;
        float[] fArr = (float[]) this.c;
        cia.d(matrix, fArr);
        boolean z = false;
        if (cia.a(fArr[0]) && cia.a(fArr[1])) {
            z = true;
        }
        ciaVar.b(z);
        return c;
    }

    public final void g(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        u2f.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((pk4) this.a).L(new cxd(this, taskCompletionSource, (byte) 19), executor);
        taskCompletionSource.getTask();
    }
}
