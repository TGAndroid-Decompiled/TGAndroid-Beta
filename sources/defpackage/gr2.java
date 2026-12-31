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
public abstract class gr2 implements x4g, q25 {
    public final Object a;
    public final Object b;
    public Object c;

    public gr2(byte b) {
        switch (b) {
            case 1:
                this.b = new AtomicInteger(0);
                this.c = new AtomicBoolean(false);
                this.a = new gk4((byte) 16);
                return;
            case 2:
            default:
                this.a = new Paint(2);
                this.b = new gga(Shader.TileMode.REPEAT);
                this.c = new float[4];
                return;
            case 3:
                this.a = new Paint(2);
                this.b = new Paint();
                this.c = new Paint(2);
                return;
        }
    }

    public final Task a(final Executor executor, Callable callable, final CancellationToken cancellationToken) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        z6i.k(z);
        if (cancellationToken.isCancellationRequested()) {
            return Tasks.forCanceled();
        }
        final CancellationTokenSource cancellationTokenSource = new CancellationTokenSource();
        final TaskCompletionSource taskCompletionSource = new TaskCompletionSource(cancellationTokenSource.getToken());
        ((gk4) this.a).Z(new w47(this, cancellationToken, cancellationTokenSource, callable, taskCompletionSource), new Executor() {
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

    public final void b(Canvas canvas, Bitmap bitmap, l4g l4gVar) {
        Paint paint = (Paint) this.c;
        paint.setShader(null);
        paint.setColor(-16777216);
        paint.setAlpha(l4gVar.a);
        RectF rectF = l4gVar.b;
        float f = l4gVar.e;
        float width = bitmap.getWidth() * f;
        float height = bitmap.getHeight() * f;
        int floor = (int) Math.floor((rectF.left - l4gVar.f) / width);
        int ceil = (int) Math.ceil((rectF.right - l4gVar.f) / width);
        int ceil2 = (int) Math.ceil((rectF.bottom - l4gVar.g) / height);
        for (int floor2 = (int) Math.floor((rectF.top - l4gVar.g) / height); floor2 < ceil2; floor2++) {
            for (int i = floor; i < ceil; i++) {
                canvas.save();
                canvas.translate((i * width) + l4gVar.f, (floor2 * height) + l4gVar.g);
                canvas.scale(f, f);
                canvas.drawBitmap(bitmap, 0.0f, 0.0f, paint);
                canvas.restore();
            }
        }
    }

    public final void c(Canvas canvas, l4g l4gVar) {
        int i = l4gVar.a;
        Paint paint = (Paint) this.a;
        if (i >= 255) {
            paint.setXfermode(kr2.a);
            paint.setAlpha(255);
        } else {
            paint.setXfermode(null);
            paint.setAlpha(l4gVar.a);
        }
        canvas.drawRect(l4gVar.b, paint);
    }

    public void e() {
        synchronized (this.b) {
            bf3 bf3Var = (bf3) this.c;
            if (bf3Var != null) {
                ((pmf) this.a).g(bf3Var);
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

    public void i(Bitmap bitmap, ut4 ut4Var, vt2 vt2Var) {
        throw new UnsupportedOperationException();
    }

    public void j(int i, long j) {
        throw new UnsupportedOperationException();
    }

    public void k(ut4 ut4Var) {
        throw new UnsupportedOperationException();
    }

    public final void o(bf3 bf3Var) {
        synchronized (this.b) {
            this.c = bf3Var;
        }
    }

    public void p(um7 um7Var) {
        throw new UnsupportedOperationException();
    }

    public abstract void q(wd3 wd3Var);

    public final boolean r(Bitmap bitmap, l4g l4gVar) {
        gga ggaVar = (gga) this.b;
        boolean c = ggaVar.c(bitmap);
        ggaVar.d.setLocalMatrix(l4gVar.d);
        Matrix matrix = l4gVar.d;
        float[] fArr = (float[]) this.c;
        gga.d(matrix, fArr);
        boolean z = false;
        if (gga.a(fArr[0]) && gga.a(fArr[1])) {
            z = true;
        }
        ggaVar.b(z);
        return c;
    }

    public void s() {
        ((pmf) this.a).f(new bf3(this, (byte) 1), true);
    }

    public final void t(Executor executor) {
        boolean z;
        if (((AtomicInteger) this.b).get() > 0) {
            z = true;
        } else {
            z = false;
        }
        z6i.k(z);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        ((gk4) this.a).Z(new kv4(this, taskCompletionSource, (byte) 22), executor);
        taskCompletionSource.getTask();
    }

    @Override
    public final void t0() {
        ((pmf) this.a).f(new bf3(this, (byte) 3), true);
    }

    public void d() {
    }

    public void l() {
    }

    public void m() {
    }

    @Override
    public void E(t25 t25Var) {
    }

    public void n(ut4 ut4Var, boolean z) {
    }

    public gr2(pmf pmfVar) {
        this.a = pmfVar;
        this.b = new Object();
    }
}
