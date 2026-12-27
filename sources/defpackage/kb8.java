package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class kb8 extends TextView {
    public final lb8 a;

    public kb8(lb8 lb8Var, Context context, int i) {
        super(context);
        this.a = lb8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        lb8 lb8Var = this.a;
        if (lb8Var.e.getAdapter() instanceof d84) {
            ((d84) lb8Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        lb8 lb8Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            ord.G1(background, lb8Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(lb8Var.b(f));
    }
}
