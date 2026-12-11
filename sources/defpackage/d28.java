package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class d28 extends TextView {
    public final e28 a;

    public d28(e28 e28Var, Context context, int i) {
        super(context);
        this.a = e28Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        e28 e28Var = this.a;
        if (e28Var.e.getAdapter() instanceof s34) {
            ((s34) e28Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        e28 e28Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            jwb.H1(background, e28Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(e28Var.b(f));
    }
}
