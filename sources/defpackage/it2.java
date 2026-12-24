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
public abstract class it2 implements bad {
    public final Object a;
    public final Object b;
    public final Object c;

    public it2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new sl4((byte) 13);
                return;
            case 2:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
            default:
                this.a = new Paint(2);
                this.b = new yna(Shader.TileMode.REPEAT);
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
        raf.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((sl4) this.a).K(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                it2 it2Var = it2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) it2Var.c;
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
                            it2Var.d();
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
                        throw new fo7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, p9d p9dVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(p9dVar.a);
        RectF rectF = p9dVar.b;
        float f = p9dVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - p9dVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - p9dVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - p9dVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - p9dVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + p9dVar.f, (floor2 * height) + p9dVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, p9d p9dVar) {
        int i = p9dVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(mt2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(p9dVar.a);
        }
        canvas.drawRect(p9dVar.b, paint);
    }

    public abstract void d();

    public abstract void e();

    public final boolean f(Bitmap bitmap, p9d p9dVar) {
        yna ynaVar = (yna) this.b;
        boolean c = ynaVar.c(bitmap);
        ynaVar.d.setLocalMatrix(p9dVar.d);
        Matrix matrix = p9dVar.d;
        float[] fArr = (float[]) this.c;
        yna.d(matrix, fArr);
        boolean z = false;
        if (yna.a(fArr[0]) && yna.a(fArr[1])) {
            z = true;
        }
        ynaVar.b(z);
        return c;
    }

    public final void g(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        raf.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((sl4) this.a).K(new y4e(this, taskCompletionSource, (byte) 19), executor);
        taskCompletionSource.getTask();
    }
}
