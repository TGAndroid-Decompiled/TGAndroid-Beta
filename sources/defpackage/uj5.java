package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class uj5 extends LinearLayout implements xxb {
    public final yw3 a;
    public boolean b;
    public int c;
    public sj5 d;
    public String e;
    public final tj5 f;
    public final xj5 h;

    public uj5(xj5 xj5Var, Context context) {
        super(context);
        this.h = xj5Var;
        this.f = new tj5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        gzb.X(textView, eyb.d5, null);
        textView.setText("t.me/addemoji/");
        yw3 yw3Var = new yw3(context, null);
        this.a = yw3Var;
        yw3Var.setLines(1);
        yw3Var.setSingleLine(true);
        yw3Var.setInputType(16384);
        yw3Var.setTextSize(1, 16.0f);
        gzb.X(yw3Var, eyb.Fe, null);
        gzb.G(yw3Var, eyb.Sc, null);
        gzb.C(yw3Var, eyb.fg, null);
        int i = eyb.Ge;
        gzb.l(yw3Var, 34, i, null);
        gzb.D(yw3Var, i, null);
        gzb.l(yw3Var, 30, eyb.He, null);
        gzb.l(yw3Var, 36, eyb.gg, null);
        yw3Var.setBackground(null);
        yw3Var.setHint(ii6.M0(2131754426, null));
        addView(textView, j3f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(yw3Var, j3f.t(-1, -2, 16, -4, 0, 0, 0));
        gzb.h(eyb.X5, null, this);
        setPadding(0, bm.M(5.0f), 0, bm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(bm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, eyb.h0);
        }
    }

    @Override
    public final void updateColors() {
        yw3 yw3Var = this.a;
        try {
            yw3Var.setHintColor(eyb.v0(null, eyb.Ge, false));
            yw3Var.setCursorColor(eyb.v0(null, eyb.He, false));
            yw3Var.setHandlesColor(eyb.v0(null, eyb.gg, false));
            invalidate();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
