package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;
public final class kh4 extends vg0 {
    public boolean K;
    public int L;
    public vh7 M;
    public float N;
    public final Paint O;
    public final sz6 P;

    public kh4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        sz6 sz6Var = new sz6();
        this.P = sz6Var;
        paint.setColor(1711276032);
        sz6Var.d(0, false);
        sz6Var.c(-1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        nb2.e(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        kh4 kh4Var;
        Canvas canvas2;
        vh7 vh7Var;
        super.onDraw(canvas);
        if (!this.K && (vh7Var = this.M) != null && !PhotoViewer.O0(vh7Var)) {
            fo l = getImageReceiver().l();
            if (l != null) {
                kh4Var = this;
                canvas2 = canvas;
                nb2.a(kh4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                kh4Var = this;
                canvas2 = canvas;
                nb2.e(kh4Var);
            }
        } else {
            kh4Var = this;
            canvas2 = canvas;
            nb2.e(kh4Var);
        }
        if (kh4Var.K && kh4Var.N > 0.0f) {
            int width = kh4Var.getWidth() / 2;
            int height = kh4Var.getHeight() / 2;
            int M = an.M(22.0f);
            float V1 = an.V1(0.5f, 1.0f, kh4Var.N);
            canvas2.save();
            float f = width;
            float f2 = height;
            canvas2.scale(V1, V1, f, f2);
            int i = (int) (kh4Var.N * 102.0f);
            Paint paint = kh4Var.O;
            paint.setAlpha(i);
            canvas2.drawCircle(f, f2, M, paint);
            float f3 = kh4Var.N;
            sz6 sz6Var = kh4Var.P;
            sz6Var.o = f3;
            sz6Var.setBounds(width - M, height - M, width + M, height + M);
            sz6Var.draw(canvas2);
            canvas2.restore();
        }
    }
}
