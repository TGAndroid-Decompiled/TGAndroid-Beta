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
public abstract class kt2 implements s6d {
    public final Object a;
    public final Object b;
    public final Object c;

    public kt2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new wl4((byte) 14);
                return;
            case 2:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
            default:
                this.a = new Paint(2);
                this.b = new yla(Shader.TileMode.REPEAT);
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
        l7f.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((wl4) this.a).L(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                kt2 kt2Var = kt2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) kt2Var.c;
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
                            kt2Var.d();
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
                        throw new bn7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, g6d g6dVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(g6dVar.a);
        RectF rectF = g6dVar.b;
        float f = g6dVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - g6dVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - g6dVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - g6dVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - g6dVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + g6dVar.f, (floor2 * height) + g6dVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, g6d g6dVar) {
        int i = g6dVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(ot2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(g6dVar.a);
        }
        canvas.drawRect(g6dVar.b, paint);
    }

    public abstract void d();

    public abstract void e();

    public final boolean f(Bitmap bitmap, g6d g6dVar) {
        yla ylaVar = (yla) this.b;
        boolean c = ylaVar.c(bitmap);
        ylaVar.d.setLocalMatrix(g6dVar.d);
        Matrix matrix = g6dVar.d;
        float[] fArr = (float[]) this.c;
        yla.d(matrix, fArr);
        boolean z = false;
        if (yla.a(fArr[0]) && yla.a(fArr[1])) {
            z = true;
        }
        ylaVar.b(z);
        return c;
    }

    public final void g(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        l7f.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((wl4) this.a).L(new n1e(this, taskCompletionSource, (byte) 19), executor);
        taskCompletionSource.getTask();
    }
}
