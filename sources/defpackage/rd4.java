package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.ui.PhotoViewer;
public final class rd4 extends cg0 {
    public boolean K;
    public int L;
    public xa7 M;
    public float N;
    public final Paint O;
    public final us6 P;

    public rd4(Context context) {
        super(context);
        this.N = 1.0f;
        Paint paint = new Paint(1);
        this.O = paint;
        us6 us6Var = new us6();
        this.P = us6Var;
        paint.setColor(1711276032);
        us6Var.d(0, false);
        us6Var.c(-1);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m92.e(this);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        rd4 rd4Var;
        Canvas canvas2;
        xa7 xa7Var;
        super.onDraw(canvas);
        if (!this.K && (xa7Var = this.M) != null && !PhotoViewer.O0(xa7Var)) {
            rn l = getImageReceiver().l();
            if (l != null) {
                rd4Var = this;
                canvas2 = canvas;
                m92.a(rd4Var, canvas2, this.L, this.M, l, getImageReceiver(), 34);
            } else {
                rd4Var = this;
                canvas2 = canvas;
                m92.e(rd4Var);
            }
        } else {
            rd4Var = this;
            canvas2 = canvas;
            m92.e(rd4Var);
        }
        if (rd4Var.K && rd4Var.N > 0.0f) {
            int width = rd4Var.getWidth() / 2;
            int height = rd4Var.getHeight() / 2;
            int M = nm.M(22.0f);
            float V1 = nm.V1(0.5f, 1.0f, rd4Var.N);
            canvas2.save();
            float f = width;
            float f2 = height;
            canvas2.scale(V1, V1, f, f2);
            int i = (int) (rd4Var.N * 102.0f);
            Paint paint = rd4Var.O;
            paint.setAlpha(i);
            canvas2.drawCircle(f, f2, M, paint);
            float f3 = rd4Var.N;
            us6 us6Var = rd4Var.P;
            us6Var.o = f3;
            us6Var.setBounds(width - M, height - M, width + M, height + M);
            us6Var.draw(canvas2);
            canvas2.restore();
        }
    }
}
