package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
public abstract class mqd extends TextView {
    public boolean a;
    public final go b;
    public final lm2 c;

    public mqd(Context context) {
        super(context);
        this.a = false;
        this.b = new go(320L, this, d93.h);
        this.c = new lm2(-1);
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
            canvas2.translate(0.0f, an.M(6.0f) * e);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            int height = getHeight() / 2;
            int width = (getWidth() / 2) - ((int) ((1.0f - e) * an.M(6.0f)));
            lm2 lm2Var = this.c;
            lm2Var.setAlpha((int) (e * 255.0f));
            lm2Var.setBounds(width - (lm2Var.getIntrinsicWidth() / 2), height - (lm2Var.getIntrinsicWidth() / 2), (lm2Var.getIntrinsicWidth() / 2) + width, (lm2Var.getIntrinsicHeight() / 2) + height);
            lm2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
