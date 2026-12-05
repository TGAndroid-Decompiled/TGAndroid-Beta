package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class c18 extends TextView {
    public final d18 a;

    public c18(d18 d18Var, Context context, int i) {
        super(context);
        this.a = d18Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        d18 d18Var = this.a;
        if (d18Var.e.getAdapter() instanceof m34) {
            ((m34) d18Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        d18 d18Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            lvb.F1(background, d18Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(d18Var.b(f));
    }
}
