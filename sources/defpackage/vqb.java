package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.TextView;
public abstract class vqb extends TextView {
    public boolean a;
    public final mm b;
    public final mi2 c;

    public vqb(Context context) {
        super(context);
        this.a = false;
        this.b = new mm(320L, this, v43.h);
        this.c = new mi2(-1);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.b.d(this.a);
        if (d < 1.0f) {
            if (d <= 0.0f) {
                canvas.save();
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            }
            canvas2.translate(0.0f, hl.M(6.0f) * d);
            super.onDraw(canvas2);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
            int height = getHeight() / 2;
            int width = (getWidth() / 2) - ((int) ((1.0f - d) * hl.M(6.0f)));
            mi2 mi2Var = this.c;
            mi2Var.setAlpha((int) (d * 255.0f));
            mi2Var.setBounds(width - (mi2Var.getIntrinsicWidth() / 2), height - (mi2Var.getIntrinsicWidth() / 2), (mi2Var.getIntrinsicWidth() / 2) + width, (mi2Var.getIntrinsicHeight() / 2) + height);
            mi2Var.draw(canvas2);
            invalidate();
        }
    }

    @Override
    public void setTextColor(int i) {
        super.setTextColor(i);
        this.c.b(i);
    }
}
