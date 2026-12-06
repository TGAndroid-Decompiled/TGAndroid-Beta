package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class j18 extends TextView {
    public final k18 a;

    public j18(k18 k18Var, Context context, int i) {
        super(context);
        this.a = k18Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k18 k18Var = this.a;
        if (k18Var.e.getAdapter() instanceof q34) {
            ((q34) k18Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        k18 k18Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            svb.H1(background, k18Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(k18Var.b(f));
    }
}
