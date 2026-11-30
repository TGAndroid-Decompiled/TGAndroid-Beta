package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class ay7 extends TextView {
    public final by7 a;

    public ay7(by7 by7Var, Context context, int i) {
        super(context);
        this.a = by7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        by7 by7Var = this.a;
        if (by7Var.e.getAdapter() instanceof u14) {
            ((u14) by7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        by7 by7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            xrb.F1(background, by7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(by7Var.b(f));
    }
}
