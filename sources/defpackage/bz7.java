package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class bz7 extends TextView {
    public final cz7 a;

    public bz7(cz7 cz7Var, Context context, int i) {
        super(context);
        this.a = cz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        cz7 cz7Var = this.a;
        if (cz7Var.e.getAdapter() instanceof q24) {
            ((q24) cz7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        cz7 cz7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            zsb.F1(background, cz7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(cz7Var.b(f));
    }
}
