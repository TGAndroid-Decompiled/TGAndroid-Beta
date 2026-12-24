package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class hk5 extends LinearLayout implements h0c {
    public final zw3 a;
    public boolean b;
    public int c;
    public ek5 d;
    public String e;
    public final gk5 f;
    public final kk5 h;

    public hk5(kk5 kk5Var, Context context) {
        super(context);
        this.h = kk5Var;
        this.f = new gk5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        r1c.X(textView, p0c.d5, null);
        textView.setText("t.me/addemoji/");
        zw3 zw3Var = new zw3(context, null);
        this.a = zw3Var;
        zw3Var.setLines(1);
        zw3Var.setSingleLine(true);
        zw3Var.setInputType(16384);
        zw3Var.setTextSize(1, 16.0f);
        r1c.X(zw3Var, p0c.Fe, null);
        r1c.G(zw3Var, p0c.Sc, null);
        r1c.C(zw3Var, p0c.fg, null);
        int i = p0c.Ge;
        r1c.l(zw3Var, 34, i, null);
        r1c.D(zw3Var, i, null);
        r1c.l(zw3Var, 30, p0c.He, null);
        r1c.l(zw3Var, 36, p0c.gg, null);
        zw3Var.setBackground(null);
        zw3Var.setHint(wi6.M0(2131754426, null));
        addView(textView, n6f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(zw3Var, n6f.t(-1, -2, 16, -4, 0, 0, 0));
        r1c.h(p0c.X5, null, this);
        setPadding(0, bm.M(5.0f), 0, bm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(bm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, p0c.h0);
        }
    }

    @Override
    public final void updateColors() {
        zw3 zw3Var = this.a;
        try {
            zw3Var.setHintColor(p0c.v0(null, p0c.Ge, false));
            zw3Var.setCursorColor(p0c.v0(null, p0c.He, false));
            zw3Var.setHandlesColor(p0c.v0(null, p0c.gg, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
