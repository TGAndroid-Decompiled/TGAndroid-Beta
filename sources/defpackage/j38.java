package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class j38 extends TextView {
    public final k38 a;

    public j38(k38 k38Var, Context context, int i) {
        super(context);
        this.a = k38Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        k38 k38Var = this.a;
        if (k38Var.e.getAdapter() instanceof i44) {
            ((i44) k38Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        k38 k38Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            cyb.F1(background, k38Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(k38Var.b(f));
    }
}
