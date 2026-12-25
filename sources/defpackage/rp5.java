package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class rp5 extends LinearLayout implements w6c {
    public final r04 a;
    public boolean b;
    public int c;
    public af5 d;
    public String e;
    public final qp5 f;
    public final up5 h;

    public rp5(up5 up5Var, Context context) {
        super(context);
        this.h = up5Var;
        this.f = new qp5(this);
        TextView k = hd9.k(context, 1, 16.0f);
        f8c.X(k, d7c.d5, null);
        k.setText("t.me/addemoji/");
        r04 r04Var = new r04(context, null);
        this.a = r04Var;
        r04Var.setLines(1);
        r04Var.setSingleLine(true);
        r04Var.setInputType(16384);
        r04Var.setTextSize(1, 16.0f);
        f8c.X(r04Var, d7c.Fe, null);
        f8c.G(r04Var, d7c.Sc, null);
        f8c.C(r04Var, d7c.fg, null);
        int i = d7c.Ge;
        f8c.l(r04Var, 34, i, null);
        f8c.D(r04Var, i, null);
        f8c.l(r04Var, 30, d7c.He, null);
        f8c.l(r04Var, 36, d7c.gg, null);
        r04Var.setBackground(null);
        r04Var.setHint(uo6.M0(2131754426, null));
        addView(k, eff.t(-2, -2, 16, 20, 0, 0, 0));
        addView(r04Var, eff.t(-1, -2, 16, -4, 0, 0, 0));
        f8c.h(d7c.X5, null, this);
        setPadding(0, cn.M(5.0f), 0, cn.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(cn.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, d7c.h0);
        }
    }

    @Override
    public final void updateColors() {
        r04 r04Var = this.a;
        try {
            r04Var.setHintColor(d7c.v0(null, d7c.Ge, false));
            r04Var.setCursorColor(d7c.v0(null, d7c.He, false));
            r04Var.setHandlesColor(d7c.v0(null, d7c.gg, false));
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
