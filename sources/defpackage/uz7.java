package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class uz7 extends TextView {
    public final vz7 a;

    public uz7(vz7 vz7Var, Context context, int i) {
        super(context);
        this.a = vz7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        vz7 vz7Var = this.a;
        if (vz7Var.e.getAdapter() instanceof l34) {
            ((l34) vz7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        vz7 vz7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            wtb.F1(background, vz7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(vz7Var.b(f));
    }
}
