package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class rj5 extends LinearLayout implements oxb {
    public final vw3 a;
    public boolean b;
    public int c;
    public pj5 d;
    public String e;
    public final qj5 f;
    public final uj5 h;

    public rj5(uj5 uj5Var, Context context) {
        super(context);
        this.h = uj5Var;
        this.f = new qj5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        xyb.X(textView, vxb.d5, null);
        textView.setText("t.me/addemoji/");
        vw3 vw3Var = new vw3(context, null);
        this.a = vw3Var;
        vw3Var.setLines(1);
        vw3Var.setSingleLine(true);
        vw3Var.setInputType(16384);
        vw3Var.setTextSize(1, 16.0f);
        xyb.X(vw3Var, vxb.Fe, null);
        xyb.G(vw3Var, vxb.Sc, null);
        xyb.C(vw3Var, vxb.fg, null);
        int i = vxb.Ge;
        xyb.l(vw3Var, 34, i, null);
        xyb.D(vw3Var, i, null);
        xyb.l(vw3Var, 30, vxb.He, null);
        xyb.l(vw3Var, 36, vxb.gg, null);
        vw3Var.setBackground(null);
        vw3Var.setHint(fi6.M0(2131754426, null));
        addView(textView, x2f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(vw3Var, x2f.t(-1, -2, 16, -4, 0, 0, 0));
        xyb.h(vxb.X5, null, this);
        setPadding(0, bm.M(5.0f), 0, bm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(bm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, vxb.h0);
        }
    }

    @Override
    public final void updateColors() {
        vw3 vw3Var = this.a;
        try {
            vw3Var.setHintColor(vxb.v0(null, vxb.Ge, false));
            vw3Var.setCursorColor(vxb.v0(null, vxb.He, false));
            vw3Var.setHandlesColor(vxb.v0(null, vxb.gg, false));
            invalidate();
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
