package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class tw7 extends TextView {
    public final uw7 a;

    public tw7(uw7 uw7Var, Context context, int i) {
        super(context);
        this.a = uw7Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        uw7 uw7Var = this.a;
        if (uw7Var.e.getAdapter() instanceof r14) {
            ((r14) uw7Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        uw7 uw7Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            pqb.F1(background, uw7Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(uw7Var.b(f));
    }
}
