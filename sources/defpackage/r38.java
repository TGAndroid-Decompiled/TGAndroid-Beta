package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class r38 extends TextView {
    public final s38 a;

    public r38(s38 s38Var, Context context, int i) {
        super(context);
        this.a = s38Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        s38 s38Var = this.a;
        if (s38Var.e.getAdapter() instanceof o44) {
            ((o44) s38Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        s38 s38Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            aje.G1(background, s38Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(s38Var.b(f));
    }
}
