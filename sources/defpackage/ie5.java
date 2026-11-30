package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ie5 extends LinearLayout implements hqb {
    public final hu3 a;
    public boolean b;
    public int c;
    public pf4 d;
    public String e;
    public final he5 f;
    public final le5 h;

    public ie5(le5 le5Var, Context context) {
        super(context);
        this.h = le5Var;
        this.f = new he5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        nrb.X(textView, pqb.j5, null);
        textView.setText("t.me/addemoji/");
        hu3 hu3Var = new hu3(context, null);
        this.a = hu3Var;
        hu3Var.setLines(1);
        hu3Var.setSingleLine(true);
        hu3Var.setInputType(16384);
        hu3Var.setTextSize(1, 16.0f);
        nrb.X(hu3Var, pqb.Le, null);
        nrb.G(hu3Var, pqb.Yc, null);
        nrb.C(hu3Var, pqb.lg, null);
        int i = pqb.Me;
        nrb.l(hu3Var, 34, i, null);
        nrb.D(hu3Var, i, null);
        nrb.l(hu3Var, 30, pqb.Ne, null);
        nrb.l(hu3Var, 36, pqb.mg, null);
        hu3Var.setBackground(null);
        hu3Var.setHint(sc6.M0(2131754426, null));
        addView(textView, que.t(-2, -2, 16, 20, 0, 0, 0));
        addView(hu3Var, que.t(-1, -2, 16, -4, 0, 0, 0));
        nrb.h(pqb.d6, null, this);
        setPadding(0, gl.M(5.0f), 0, gl.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(gl.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, pqb.j0);
        }
    }

    @Override
    public final void updateColors() {
        hu3 hu3Var = this.a;
        try {
            hu3Var.setHintColor(pqb.w0(null, pqb.Me, false));
            hu3Var.setCursorColor(pqb.w0(null, pqb.Ne, false));
            hu3Var.setHandlesColor(pqb.w0(null, pqb.mg, false));
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
