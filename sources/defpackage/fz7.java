package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class fz7 extends TextView {
    public final gz7 a;

    public fz7(gz7 gz7Var, Context context, int i) {
        super(context);
        this.a = gz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        gz7 gz7Var = this.a;
        if (gz7Var.e.getAdapter() instanceof q24) {
            ((q24) gz7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        gz7 gz7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            etb.F1(background, gz7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(gz7Var.b(f));
    }
}
