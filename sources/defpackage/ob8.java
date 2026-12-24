package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class ob8 extends TextView {
    public final pb8 a;

    public ob8(pb8 pb8Var, Context context, int i) {
        super(context);
        this.a = pb8Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        pb8 pb8Var = this.a;
        if (pb8Var.e.getAdapter() instanceof j84) {
            ((j84) pb8Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        pb8 pb8Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            l8c.G1(background, pb8Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(pb8Var.b(f));
    }
}
