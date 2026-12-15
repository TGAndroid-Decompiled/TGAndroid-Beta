package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class k38 extends TextView {
    public final l38 a;

    public k38(l38 l38Var, Context context, int i) {
        super(context);
        this.a = l38Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l38 l38Var = this.a;
        if (l38Var.e.getAdapter() instanceof j44) {
            ((j44) l38Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        l38 l38Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            eyb.F1(background, l38Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(l38Var.b(f));
    }
}
