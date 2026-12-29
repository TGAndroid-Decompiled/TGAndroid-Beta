package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;
public final class sd4 extends cg0 {
    public boolean K;
    public int L;
    public dc7 M;
    public float N;
    public final Paint O;
    public final bu6 P;

    public sd4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        bu6 bu6Var = new bu6();
        this.P = bu6Var;
        paint.setColor(1711276032);
        bu6Var.d(0, false);
        bu6Var.c(-1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n92.g(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        sd4 sd4Var;
        Canvas canvas2;
        dc7 dc7Var;
        super.onDraw(canvas);
        if (!this.K && (dc7Var = this.M) != null && !PhotoViewer.O0(dc7Var)) {
            rn l = getImageReceiver().l();
            if (l != null) {
                sd4Var = this;
                canvas2 = canvas;
                n92.b(sd4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                sd4Var = this;
                canvas2 = canvas;
                n92.g(sd4Var);
            }
        } else {
            sd4Var = this;
            canvas2 = canvas;
            n92.g(sd4Var);
        }
        if (sd4Var.K && sd4Var.N > 0.0f) {
            int width = sd4Var.getWidth() / 2;
            int height = sd4Var.getHeight() / 2;
            int M = nm.M(22.0f);
            float V1 = nm.V1(0.5f, 1.0f, sd4Var.N);
            canvas2.save();
            float f = width;
            float f2 = height;
            canvas2.scale(V1, V1, f, f2);
            int i = (int) (sd4Var.N * 102.0f);
            Paint paint = sd4Var.O;
            paint.setAlpha(i);
            canvas2.drawCircle(f, f2, M, paint);
            float f3 = sd4Var.N;
            bu6 bu6Var = sd4Var.P;
            bu6Var.o = f3;
            bu6Var.setBounds(width - M, height - M, width + M, height + M);
            bu6Var.draw(canvas2);
            canvas2.restore();
        }
    }
}
