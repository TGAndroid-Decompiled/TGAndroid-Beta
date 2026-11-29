package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class dx7 extends TextView {
    public final ex7 a;

    public dx7(ex7 ex7Var, Context context, int i) {
        super(context);
        this.a = ex7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        ex7 ex7Var = this.a;
        if (ex7Var.e.getAdapter() instanceof n24) {
            ((n24) ex7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        ex7 ex7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            brb.F1(background, ex7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(ex7Var.b(f));
    }
}
