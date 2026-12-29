package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.TextView;
public final class k58 extends TextView {
    public final l58 a;

    public k58(l58 l58Var, Context context, int i) {
        super(context);
        this.a = l58Var;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        l58 l58Var = this.a;
        if (l58Var.e.getAdapter() instanceof p44) {
            ((p44) l58Var.e.getAdapter()).getClass();
        }
    }

    @Override
    public final void setSelected(boolean z) {
        float f;
        float f2;
        super.setSelected(z);
        Drawable background = getBackground();
        l58 l58Var = this.a;
        if (background != null) {
            if (z) {
                f2 = 0.1f;
            } else {
                f2 = 0.05f;
            }
            yle.G1(background, l58Var.b(f2), true);
        }
        if (z) {
            f = 0.8f;
        } else {
            f = 0.6f;
        }
        setTextColor(l58Var.b(f));
    }
}
