package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class tj5 extends LinearLayout implements vxb {
    public final xw3 a;
    public boolean b;
    public int c;
    public rj5 d;
    public String e;
    public final sj5 f;
    public final wj5 h;

    public tj5(wj5 wj5Var, Context context) {
        super(context);
        this.h = wj5Var;
        this.f = new sj5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        ezb.X(textView, cyb.d5, null);
        textView.setText("t.me/addemoji/");
        xw3 xw3Var = new xw3(context, null);
        this.a = xw3Var;
        xw3Var.setLines(1);
        xw3Var.setSingleLine(true);
        xw3Var.setInputType(16384);
        xw3Var.setTextSize(1, 16.0f);
        ezb.X(xw3Var, cyb.Fe, null);
        ezb.G(xw3Var, cyb.Sc, null);
        ezb.C(xw3Var, cyb.fg, null);
        int i = cyb.Ge;
        ezb.l(xw3Var, 34, i, null);
        ezb.D(xw3Var, i, null);
        ezb.l(xw3Var, 30, cyb.He, null);
        ezb.l(xw3Var, 36, cyb.gg, null);
        xw3Var.setBackground(null);
        xw3Var.setHint(hi6.M0(2131754426, null));
        addView(textView, h3f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(xw3Var, h3f.t(-1, -2, 16, -4, 0, 0, 0));
        ezb.h(cyb.X5, null, this);
        setPadding(0, bm.M(5.0f), 0, bm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(bm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, cyb.h0);
        }
    }

    @Override
    public final void updateColors() {
        xw3 xw3Var = this.a;
        try {
            xw3Var.setHintColor(cyb.v0(null, cyb.Ge, false));
            xw3Var.setCursorColor(cyb.v0(null, cyb.He, false));
            xw3Var.setHandlesColor(cyb.v0(null, cyb.gg, false));
            invalidate();
        } catch (Exception e) {
            bg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
