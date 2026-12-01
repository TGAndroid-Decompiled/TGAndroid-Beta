package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class ez7 extends TextView {
    public final fz7 a;

    public ez7(fz7 fz7Var, Context context, int i) {
        super(context);
        this.a = fz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        fz7 fz7Var = this.a;
        if (fz7Var.e.getAdapter() instanceof r24) {
            ((r24) fz7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        fz7 fz7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            ctb.F1(background, fz7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(fz7Var.b(f));
    }
}
