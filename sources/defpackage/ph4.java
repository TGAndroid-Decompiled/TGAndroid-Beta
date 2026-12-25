package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;
public final class ph4 extends yg0 {
    public boolean K;
    public int L;
    public qh7 M;
    public float N;
    public final Paint O;
    public final lz6 P;

    public ph4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        lz6 lz6Var = new lz6();
        this.P = lz6Var;
        paint.setColor(1711276032);
        lz6Var.d(0, false);
        lz6Var.c(-1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        tb2.e(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        ph4 ph4Var;
        Canvas canvas2;
        qh7 qh7Var;
        super.onDraw(canvas);
        if (!this.K && (qh7Var = this.M) != null && !PhotoViewer.O0(qh7Var)) {
            ho l = getImageReceiver().l();
            if (l != null) {
                ph4Var = this;
                canvas2 = canvas;
                tb2.a(ph4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                ph4Var = this;
                canvas2 = canvas;
                tb2.e(ph4Var);
            }
        } else {
            ph4Var = this;
            canvas2 = canvas;
            tb2.e(ph4Var);
        }
        if (ph4Var.K && ph4Var.N > 0.0f) {
            int width = ph4Var.getWidth() / 2;
            int height = ph4Var.getHeight() / 2;
            int M = cn.M(22.0f);
            float V1 = cn.V1(0.5f, 1.0f, ph4Var.N);
            canvas2.save();
            float f = width;
            float f2 = height;
            canvas2.scale(V1, V1, f, f2);
            int i = (int) (ph4Var.N * 102.0f);
            Paint paint = ph4Var.O;
            paint.setAlpha(i);
            canvas2.drawCircle(f, f2, M, paint);
            float f3 = ph4Var.N;
            lz6 lz6Var = ph4Var.P;
            lz6Var.o = f3;
            lz6Var.setBounds(width - M, height - M, width + M, height + M);
            lz6Var.draw(canvas2);
            canvas2.restore();
        }
    }
}
