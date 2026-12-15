package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class m38 extends TextView {
    public final n38 a;

    public m38(n38 n38Var, Context context, int i) {
        super(context);
        this.a = n38Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        n38 n38Var = this.a;
        if (n38Var.e.getAdapter() instanceof j44) {
            ((j44) n38Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        n38 n38Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            gyb.F1(background, n38Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(n38Var.b(f));
    }
}
