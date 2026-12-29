package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class bk5 extends LinearLayout implements rle {
    public final ox3 a;
    public boolean b;
    public int c;
    public va5 d;
    public String e;
    public final ak5 f;
    public final ek5 h;

    public bk5(ek5 ek5Var, Context context) {
        super(context);
        this.h = ek5Var;
        this.f = new ak5(this);
        TextView k = y69.k(context, 1, 16.0f);
        ane.X(k, yle.d5, null);
        k.setText("t.me/addemoji/");
        ox3 ox3Var = new ox3(context, null);
        this.a = ox3Var;
        ox3Var.setLines(1);
        ox3Var.setSingleLine(true);
        ox3Var.setInputType(16384);
        ox3Var.setTextSize(1, 16.0f);
        ane.X(ox3Var, yle.Fe, null);
        ane.G(ox3Var, yle.Sc, null);
        ane.C(ox3Var, yle.fg, null);
        int i = yle.Ge;
        ane.l(ox3Var, 34, i, null);
        ane.D(ox3Var, i, null);
        ane.l(ox3Var, 30, yle.He, null);
        ane.l(ox3Var, 36, yle.gg, null);
        ox3Var.setBackground(null);
        ox3Var.setHint(fj6.M0(2131754426, null));
        addView(k, euh.t(-2, -2, 16, 20, 0, 0, 0));
        addView(ox3Var, euh.t(-1, -2, 16, -4, 0, 0, 0));
        ane.h(yle.X5, null, this);
        setPadding(0, nm.M(5.0f), 0, nm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(nm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, yle.h0);
        }
    }

    @Override
    public final void updateColors() {
        ox3 ox3Var = this.a;
        try {
            ox3Var.setHintColor(yle.v0(null, yle.Ge, false));
            ox3Var.setCursorColor(yle.v0(null, yle.He, false));
            ox3Var.setHandlesColor(yle.v0(null, yle.gg, false));
            invalidate();
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
