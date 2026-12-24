package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
public abstract class mzb extends TextView {
    public boolean a;
    public final gn b;
    public final nk2 c;

    public mzb(Context context) {
        super(context);
        this.a = false;
        this.b = new gn(320L, this, a73.h);
        this.c = new nk2(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.b.e(this.a);
        if (e < 1.0f) {
            if (e <= 0.0f) {
                canvas.save();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            }
            canvas2.translate(0.0f, bm.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int height = getHeight() / 2;
            int width = (getWidth() / 2) - ((int) ((1.0f - e) * bm.M(6.0f)));
            nk2 nk2Var = this.c;
            nk2Var.setAlpha((int) (e * 255.0f));
            nk2Var.setBounds(width - (nk2Var.getIntrinsicWidth() / 2), height - (nk2Var.getIntrinsicWidth() / 2), (nk2Var.getIntrinsicWidth() / 2) + width, (nk2Var.getIntrinsicHeight() / 2) + height);
            nk2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
