package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class mp5 extends LinearLayout implements hrd {
    public final o04 a;
    public boolean b;
    public int c;
    public xe5 d;
    public String e;
    public final lp5 f;
    public final pp5 h;

    public mp5(pp5 pp5Var, Context context) {
        super(context);
        this.h = pp5Var;
        this.f = new lp5(this);
        TextView k = de9.k(context, 1, 16.0f);
        qsd.X(k, ord.d5, null);
        k.setText("t.me/addemoji/");
        o04 o04Var = new o04(context, null);
        this.a = o04Var;
        o04Var.setLines(1);
        o04Var.setSingleLine(true);
        o04Var.setInputType(16384);
        o04Var.setTextSize(1, 16.0f);
        qsd.X(o04Var, ord.Fe, null);
        qsd.G(o04Var, ord.Sc, null);
        qsd.C(o04Var, ord.fg, null);
        int i = ord.Ge;
        qsd.l(o04Var, 34, i, null);
        qsd.D(o04Var, i, null);
        qsd.l(o04Var, 30, ord.He, null);
        qsd.l(o04Var, 36, ord.gg, null);
        o04Var.setBackground(null);
        o04Var.setHint(qo6.M0(2131754426, null));
        addView(k, tzg.t(-2, -2, 16, 20, 0, 0, 0));
        addView(o04Var, tzg.t(-1, -2, 16, -4, 0, 0, 0));
        qsd.h(ord.X5, null, this);
        setPadding(0, an.M(5.0f), 0, an.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(an.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void updateColors() {
        o04 o04Var = this.a;
        try {
            o04Var.setHintColor(ord.v0(null, ord.Ge, false));
            o04Var.setCursorColor(ord.v0(null, ord.He, false));
            o04Var.setHandlesColor(ord.v0(null, ord.gg, false));
            invalidate();
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
