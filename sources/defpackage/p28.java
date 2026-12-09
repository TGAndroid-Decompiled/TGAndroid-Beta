package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class p28 extends TextView {
    public final q28 a;

    public p28(q28 q28Var, Context context, int i) {
        super(context);
        this.a = q28Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        q28 q28Var = this.a;
        if (q28Var.e.getAdapter() instanceof u34) {
            ((u34) q28Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        q28 q28Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            nwb.H1(background, q28Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(q28Var.b(f));
    }
}
