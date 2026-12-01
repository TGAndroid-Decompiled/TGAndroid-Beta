package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class kg5 extends LinearLayout implements vsb {
    public final gv3 a;
    public boolean b;
    public int c;
    public oh4 d;
    public String e;
    public final jg5 f;
    public final ng5 h;

    public kg5(ng5 ng5Var, Context context) {
        super(context);
        this.h = ng5Var;
        this.f = new jg5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        aub.X(textView, ctb.j5, null);
        textView.setText("t.me/addemoji/");
        gv3 gv3Var = new gv3(context, null);
        this.a = gv3Var;
        gv3Var.setLines(1);
        gv3Var.setSingleLine(true);
        gv3Var.setInputType(16384);
        gv3Var.setTextSize(1, 16.0f);
        aub.X(gv3Var, ctb.Le, null);
        aub.G(gv3Var, ctb.Yc, null);
        aub.C(gv3Var, ctb.lg, null);
        int i = ctb.Me;
        aub.l(gv3Var, 34, i, null);
        aub.D(gv3Var, i, null);
        aub.l(gv3Var, 30, ctb.Ne, null);
        aub.l(gv3Var, 36, ctb.mg, null);
        gv3Var.setBackground(null);
        gv3Var.setHint(ve6.M0(2131754426, null));
        addView(textView, uxe.t(-2, -2, 16, 20, 0, 0, 0));
        addView(gv3Var, uxe.t(-1, -2, 16, -4, 0, 0, 0));
        aub.h(ctb.d6, null, this);
        setPadding(0, gl.M(5.0f), 0, gl.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(gl.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ctb.j0);
        }
    }

    @Override
    public final void updateColors() {
        gv3 gv3Var = this.a;
        try {
            gv3Var.setHintColor(ctb.w0(null, ctb.Me, false));
            gv3Var.setCursorColor(ctb.w0(null, ctb.Ne, false));
            gv3Var.setHandlesColor(ctb.w0(null, ctb.mg, false));
            invalidate();
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
