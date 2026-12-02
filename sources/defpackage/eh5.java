package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class eh5 extends LinearLayout implements ptb {
    public final zv3 a;
    public boolean b;
    public int c;
    public ji4 d;
    public String e;
    public final dh5 f;
    public final hh5 h;

    public eh5(hh5 hh5Var, Context context) {
        super(context);
        this.h = hh5Var;
        this.f = new dh5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        vub.X(textView, xtb.j5, null);
        textView.setText("t.me/addemoji/");
        zv3 zv3Var = new zv3(context, null);
        this.a = zv3Var;
        zv3Var.setLines(1);
        zv3Var.setSingleLine(true);
        zv3Var.setInputType(16384);
        zv3Var.setTextSize(1, 16.0f);
        vub.X(zv3Var, xtb.Le, null);
        vub.G(zv3Var, xtb.Yc, null);
        vub.C(zv3Var, xtb.lg, null);
        int i = xtb.Me;
        vub.l(zv3Var, 34, i, null);
        vub.D(zv3Var, i, null);
        vub.l(zv3Var, 30, xtb.Ne, null);
        vub.l(zv3Var, 36, xtb.mg, null);
        zv3Var.setBackground(null);
        zv3Var.setHint(pf6.M0(2131754426, null));
        addView(textView, tye.t(-2, -2, 16, 20, 0, 0, 0));
        addView(zv3Var, tye.t(-1, -2, 16, -4, 0, 0, 0));
        vub.h(xtb.d6, null, this);
        setPadding(0, ol.M(5.0f), 0, ol.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(ol.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void updateColors() {
        zv3 zv3Var = this.a;
        try {
            zv3Var.setHintColor(xtb.w0(null, xtb.Me, false));
            zv3Var.setCursorColor(xtb.w0(null, xtb.Ne, false));
            zv3Var.setHandlesColor(xtb.w0(null, xtb.mg, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
