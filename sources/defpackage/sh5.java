package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class sh5 extends LinearLayout implements kvb {
    public final fw3 a;
    public boolean b;
    public int c;
    public zh4 d;
    public String e;
    public final rh5 f;
    public final wh5 h;

    public sh5(wh5 wh5Var, Context context) {
        super(context);
        this.h = wh5Var;
        this.f = new rh5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.j5, null);
        textView.setText("t.me/addemoji/");
        fw3 fw3Var = new fw3(context, null);
        this.a = fw3Var;
        fw3Var.setLines(1);
        fw3Var.setSingleLine(true);
        fw3Var.setInputType(16384);
        fw3Var.setTextSize(1, 16.0f);
        qwb.X(fw3Var, svb.Le, null);
        qwb.G(fw3Var, svb.Yc, null);
        qwb.C(fw3Var, svb.lg, null);
        int i = svb.Me;
        qwb.l(fw3Var, 34, i, null);
        qwb.D(fw3Var, i, null);
        qwb.l(fw3Var, 30, svb.Ne, null);
        qwb.l(fw3Var, 36, svb.mg, null);
        fw3Var.setBackground(null);
        fw3Var.setHint(fg6.M0(2131754426, null));
        addView(textView, n0f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(fw3Var, n0f.t(-1, -2, 16, -4, 0, 0, 0));
        qwb.h(svb.d6, null, this);
        setPadding(0, ul.M(5.0f), 0, ul.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(ul.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, svb.j0);
        }
    }

    @Override
    public final void updateColors() {
        fw3 fw3Var = this.a;
        try {
            fw3Var.setHintColor(svb.x0(null, svb.Me, false));
            fw3Var.setCursorColor(svb.x0(null, svb.Ne, false));
            fw3Var.setHandlesColor(svb.x0(null, svb.mg, false));
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
