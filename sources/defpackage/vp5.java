package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class vp5 extends LinearLayout implements e8c {
    public final t04 a;
    public boolean b;
    public int c;
    public ef5 d;
    public String e;
    public final up5 f;
    public final yp5 h;

    public vp5(yp5 yp5Var, Context context) {
        super(context);
        this.h = yp5Var;
        this.f = new up5(this);
        TextView k = dg9.k(context, 1, 16.0f);
        n9c.X(k, l8c.d5, null);
        k.setText("t.me/addemoji/");
        t04 t04Var = new t04(context, null);
        this.a = t04Var;
        t04Var.setLines(1);
        t04Var.setSingleLine(true);
        t04Var.setInputType(16384);
        t04Var.setTextSize(1, 16.0f);
        n9c.X(t04Var, l8c.Fe, null);
        n9c.G(t04Var, l8c.Sc, null);
        n9c.C(t04Var, l8c.fg, null);
        int i = l8c.Ge;
        n9c.l(t04Var, 34, i, null);
        n9c.D(t04Var, i, null);
        n9c.l(t04Var, 30, l8c.He, null);
        n9c.l(t04Var, 36, l8c.gg, null);
        t04Var.setBackground(null);
        t04Var.setHint(xo6.M0(2131754426, null));
        addView(k, mgf.t(-2, -2, 16, 20, 0, 0, 0));
        addView(t04Var, mgf.t(-1, -2, 16, -4, 0, 0, 0));
        n9c.h(l8c.X5, null, this);
        setPadding(0, cn.M(5.0f), 0, cn.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(cn.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, l8c.h0);
        }
    }

    @Override
    public final void updateColors() {
        t04 t04Var = this.a;
        try {
            t04Var.setHintColor(l8c.v0(null, l8c.Ge, false));
            t04Var.setCursorColor(l8c.v0(null, l8c.He, false));
            t04Var.setHandlesColor(l8c.v0(null, l8c.gg, false));
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
