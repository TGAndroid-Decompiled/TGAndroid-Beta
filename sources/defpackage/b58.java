package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class b58 extends TextView {
    public final c58 a;

    public b58(c58 c58Var, Context context, int i) {
        super(context);
        this.a = c58Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        c58 c58Var = this.a;
        if (c58Var.e.getAdapter() instanceof h44) {
            ((h44) c58Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        c58 c58Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            p0c.F1(background, c58Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(c58Var.b(f));
    }
}
