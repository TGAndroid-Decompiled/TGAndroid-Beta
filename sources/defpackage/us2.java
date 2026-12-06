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
public abstract class us2 implements c4d {
    public final Object a;
    public final Object b;
    public final Object c;

    public us2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new dl4((byte) 13);
                return;
            case 2:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
            default:
                this.a = new Paint(2);
                this.b = new vja(Shader.TileMode.REPEAT);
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
        r4f.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((dl4) this.a).L(new Runnable() {
            @Override
            public final void run() {
                Callable callable2 = callable;
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                us2 us2Var = us2.this;
                AtomicBoolean atomicBoolean = (AtomicBoolean) us2Var.c;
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
                            us2Var.d();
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
                        throw new hl7("Internal error has occurred when executing ML Kit tasks", e);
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

    public final void b(Canvas canvas, Bitmap bitmap, q3d q3dVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(q3dVar.a);
        RectF rectF = q3dVar.b;
        float f = q3dVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - q3dVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - q3dVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - q3dVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - q3dVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + q3dVar.f, (floor2 * height) + q3dVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, q3d q3dVar) {
        int i = q3dVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(ys2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(q3dVar.a);
        }
        canvas.drawRect(q3dVar.b, paint);
    }

    public abstract void d();

    public abstract void e();

    public final boolean f(Bitmap bitmap, q3d q3dVar) {
        vja vjaVar = (vja) this.b;
        boolean c = vjaVar.c(bitmap);
        vjaVar.d.setLocalMatrix(q3dVar.d);
        Matrix matrix = q3dVar.d;
        float[] fArr = (float[]) this.c;
        vja.d(matrix, fArr);
        boolean z = false;
        if (vja.a(fArr[0]) && vja.a(fArr[1])) {
            z = true;
        }
        vjaVar.b(z);
        return c;
    }

    public final void g(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        r4f.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((dl4) this.a).L(new xyd(this, taskCompletionSource, (byte) 19), executor);
        taskCompletionSource.getTask();
    }
}
