package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class jg5 extends LinearLayout implements ssb {
    public final fv3 a;
    public boolean b;
    public int c;
    public nh4 d;
    public String e;
    public final ig5 f;
    public final mg5 h;

    public jg5(mg5 mg5Var, Context context) {
        super(context);
        this.h = mg5Var;
        this.f = new ig5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        xtb.X(textView, zsb.j5, null);
        textView.setText("t.me/addemoji/");
        fv3 fv3Var = new fv3(context, null);
        this.a = fv3Var;
        fv3Var.setLines(1);
        fv3Var.setSingleLine(true);
        fv3Var.setInputType(16384);
        fv3Var.setTextSize(1, 16.0f);
        xtb.X(fv3Var, zsb.Le, null);
        xtb.G(fv3Var, zsb.Yc, null);
        xtb.C(fv3Var, zsb.lg, null);
        int i = zsb.Me;
        xtb.l(fv3Var, 34, i, null);
        xtb.D(fv3Var, i, null);
        xtb.l(fv3Var, 30, zsb.Ne, null);
        xtb.l(fv3Var, 36, zsb.mg, null);
        fv3Var.setBackground(null);
        fv3Var.setHint(ue6.M0(2131754426, null));
        addView(textView, rxe.t(-2, -2, 16, 20, 0, 0, 0));
        addView(fv3Var, rxe.t(-1, -2, 16, -4, 0, 0, 0));
        xtb.h(zsb.d6, null, this);
        setPadding(0, gl.M(5.0f), 0, gl.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(gl.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, zsb.j0);
        }
    }

    @Override
    public final void updateColors() {
        fv3 fv3Var = this.a;
        try {
            fv3Var.setHintColor(zsb.w0(null, zsb.Me, false));
            fv3Var.setCursorColor(zsb.w0(null, zsb.Ne, false));
            fv3Var.setHandlesColor(zsb.w0(null, zsb.mg, false));
            invalidate();
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
