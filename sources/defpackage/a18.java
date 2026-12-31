package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class a18 extends TextView {
    public final b18 a;

    public a18(b18 b18Var, Context context, int i) {
        super(context);
        this.a = b18Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        b18 b18Var = this.a;
        if (b18Var.e.getAdapter() instanceof u24) {
            ((u24) b18Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        b18 b18Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            ave.G1(background, b18Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(b18Var.b(f));
    }
}
