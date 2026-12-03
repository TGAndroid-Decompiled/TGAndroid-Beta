package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class fh5 extends LinearLayout implements ptb {
    public final aw3 a;
    public boolean b;
    public int c;
    public ji4 d;
    public String e;
    public final eh5 f;
    public final ih5 h;

    public fh5(ih5 ih5Var, Context context) {
        super(context);
        this.h = ih5Var;
        this.f = new eh5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.j5, null);
        textView.setText("t.me/addemoji/");
        aw3 aw3Var = new aw3(context, null);
        this.a = aw3Var;
        aw3Var.setLines(1);
        aw3Var.setSingleLine(true);
        aw3Var.setInputType(16384);
        aw3Var.setTextSize(1, 16.0f);
        uub.X(aw3Var, wtb.Le, null);
        uub.G(aw3Var, wtb.Yc, null);
        uub.C(aw3Var, wtb.lg, null);
        int i = wtb.Me;
        uub.l(aw3Var, 34, i, null);
        uub.D(aw3Var, i, null);
        uub.l(aw3Var, 30, wtb.Ne, null);
        uub.l(aw3Var, 36, wtb.mg, null);
        aw3Var.setBackground(null);
        aw3Var.setHint(qf6.M0(2131754426, null));
        addView(textView, sye.t(-2, -2, 16, 20, 0, 0, 0));
        addView(aw3Var, sye.t(-1, -2, 16, -4, 0, 0, 0));
        uub.h(wtb.d6, null, this);
        setPadding(0, pl.M(5.0f), 0, pl.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(pl.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void updateColors() {
        aw3 aw3Var = this.a;
        try {
            aw3Var.setHintColor(wtb.w0(null, wtb.Me, false));
            aw3Var.setCursorColor(wtb.w0(null, wtb.Ne, false));
            aw3Var.setHandlesColor(wtb.w0(null, wtb.mg, false));
            invalidate();
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
