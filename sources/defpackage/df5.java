package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class df5 extends LinearLayout implements tqb {
    public final gv3 a;
    public boolean b;
    public int c;
    public vf4 d;
    public String e;
    public final cf5 f;
    public final gf5 h;

    public df5(gf5 gf5Var, Context context) {
        super(context);
        this.h = gf5Var;
        this.f = new cf5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        asb.X(textView, brb.j5, null);
        textView.setText("t.me/addemoji/");
        gv3 gv3Var = new gv3(context, null);
        this.a = gv3Var;
        gv3Var.setLines(1);
        gv3Var.setSingleLine(true);
        gv3Var.setInputType(16384);
        gv3Var.setTextSize(1, 16.0f);
        asb.X(gv3Var, brb.Le, null);
        asb.G(gv3Var, brb.Yc, null);
        asb.C(gv3Var, brb.lg, null);
        int i = brb.Me;
        asb.l(gv3Var, 34, i, null);
        asb.D(gv3Var, i, null);
        asb.l(gv3Var, 30, brb.Ne, null);
        asb.l(gv3Var, 36, brb.mg, null);
        gv3Var.setBackground(null);
        gv3Var.setHint(nd6.M0(2131754426, null));
        addView(textView, dve.t(-2, -2, 16, 20, 0, 0, 0));
        addView(gv3Var, dve.t(-1, -2, 16, -4, 0, 0, 0));
        asb.h(brb.d6, null, this);
        setPadding(0, hm.L(5.0f), 0, hm.L(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(hm.L(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, brb.j0);
        }
    }

    @Override
    public final void updateColors() {
        gv3 gv3Var = this.a;
        try {
            gv3Var.setHintColor(brb.w0(null, brb.Me, false));
            gv3Var.setCursorColor(brb.w0(null, brb.Ne, false));
            gv3Var.setHandlesColor(brb.w0(null, brb.mg, false));
            invalidate();
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
