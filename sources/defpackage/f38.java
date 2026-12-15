package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class f38 extends TextView {
    public final g38 a;

    public f38(g38 g38Var, Context context, int i) {
        super(context);
        this.a = g38Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        g38 g38Var = this.a;
        if (g38Var.e.getAdapter() instanceof g44) {
            ((g44) g38Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        g38 g38Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            vxb.F1(background, g38Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(g38Var.b(f));
    }
}
