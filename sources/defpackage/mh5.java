package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class mh5 extends LinearLayout implements evb {
    public final bw3 a;
    public boolean b;
    public int c;
    public vh4 d;
    public String e;
    public final lh5 f;
    public final qh5 h;

    public mh5(qh5 qh5Var, Context context) {
        super(context);
        this.h = qh5Var;
        this.f = new lh5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        jwb.X(textView, lvb.j5, null);
        textView.setText("t.me/addemoji/");
        bw3 bw3Var = new bw3(context, null);
        this.a = bw3Var;
        bw3Var.setLines(1);
        bw3Var.setSingleLine(true);
        bw3Var.setInputType(16384);
        bw3Var.setTextSize(1, 16.0f);
        jwb.X(bw3Var, lvb.Le, null);
        jwb.G(bw3Var, lvb.Yc, null);
        jwb.C(bw3Var, lvb.lg, null);
        int i = lvb.Me;
        jwb.l(bw3Var, 34, i, null);
        jwb.D(bw3Var, i, null);
        jwb.l(bw3Var, 30, lvb.Ne, null);
        jwb.l(bw3Var, 36, lvb.mg, null);
        bw3Var.setBackground(null);
        bw3Var.setHint(ag6.M0(2131754426, null));
        addView(textView, j0f.t(-2, -2, 16, 20, 0, 0, 0));
        addView(bw3Var, j0f.t(-1, -2, 16, -4, 0, 0, 0));
        jwb.h(lvb.d6, null, this);
        setPadding(0, pl.M(5.0f), 0, pl.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(pl.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, lvb.j0);
        }
    }

    @Override
    public final void updateColors() {
        bw3 bw3Var = this.a;
        try {
            bw3Var.setHintColor(lvb.w0(null, lvb.Me, false));
            bw3Var.setCursorColor(lvb.w0(null, lvb.Ne, false));
            bw3Var.setHandlesColor(lvb.w0(null, lvb.mg, false));
            invalidate();
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
