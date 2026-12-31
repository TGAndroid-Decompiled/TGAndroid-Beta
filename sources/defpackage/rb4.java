package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;
public final class rb4 extends wf0 {
    public boolean K;
    public int L;
    public z77 M;
    public float N;
    public final Paint O;
    public final fq6 P;

    public rb4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        fq6 fq6Var = new fq6();
        this.P = fq6Var;
        paint.setColor(1711276032);
        fq6Var.d(0, false);
        fq6Var.c(-1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g82.g(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rb4 rb4Var;
        Canvas canvas2;
        z77 z77Var;
        super.onDraw(canvas);
        if (!this.K && (z77Var = this.M) != null && !PhotoViewer.N0(z77Var)) {
            tn l = getImageReceiver().l();
            if (l != null) {
                rb4Var = this;
                canvas2 = canvas;
                g82.b(rb4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                rb4Var = this;
                canvas2 = canvas;
                g82.g(rb4Var);
            }
        } else {
            rb4Var = this;
            canvas2 = canvas;
            g82.g(rb4Var);
        }
        if (rb4Var.K && rb4Var.N > 0.0f) {
            int width = rb4Var.getWidth() / 2;
            int height = rb4Var.getHeight() / 2;
            int M = pm.M(22.0f);
            float V1 = pm.V1(0.5f, 1.0f, rb4Var.N);
            canvas2.save();
            float f = width;
            float f2 = height;
            canvas2.scale(V1, V1, f, f2);
            int i = (int) (rb4Var.N * 102.0f);
            Paint paint = rb4Var.O;
            paint.setAlpha(i);
            canvas2.drawCircle(f, f2, M, paint);
            float f3 = rb4Var.N;
            fq6 fq6Var = rb4Var.P;
            fq6Var.o = f3;
            fq6Var.setBounds(width - M, height - M, width + M, height + M);
            fq6Var.draw(canvas2);
            canvas2.restore();
        }
    }
}
