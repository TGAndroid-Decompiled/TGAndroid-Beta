package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class ah5 extends LinearLayout implements tue {
    public final xv3 a;
    public boolean b;
    public int c;
    public b85 d;
    public String e;
    public final ez4 f;
    public final ch5 h;

    public ah5(ch5 ch5Var, Context context) {
        super(context);
        this.h = ch5Var;
        this.f = new ez4(this, (byte) 6);
        TextView k = dd8.k(context, 1, 16.0f);
        bwe.X(k, ave.d5, null);
        k.setText("t.me/addemoji/");
        xv3 xv3Var = new xv3(context, null);
        this.a = xv3Var;
        xv3Var.setLines(1);
        xv3Var.setSingleLine(true);
        xv3Var.setInputType(16384);
        xv3Var.setTextSize(1, 16.0f);
        bwe.X(xv3Var, ave.Fe, null);
        bwe.G(xv3Var, ave.Sc, null);
        bwe.C(xv3Var, ave.fg, null);
        int i = ave.Ge;
        bwe.l(xv3Var, 34, i, null);
        bwe.D(xv3Var, i, null);
        bwe.l(xv3Var, 30, ave.He, null);
        bwe.l(xv3Var, 36, ave.gg, null);
        xv3Var.setBackground(null);
        xv3Var.setHint(rf6.M0(2131754426, null));
        addView(k, g2i.t(-2, -2, 16, 20, 0, 0, 0));
        addView(xv3Var, g2i.t(-1, -2, 16, -4, 0, 0, 0));
        bwe.h(ave.X5, null, this);
        setPadding(0, pm.M(5.0f), 0, pm.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(pm.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, ave.h0);
        }
    }

    @Override
    public final void updateColors() {
        xv3 xv3Var = this.a;
        try {
            xv3Var.setHintColor(ave.v0(null, ave.Ge, false));
            xv3Var.setCursorColor(ave.v0(null, ave.He, false));
            xv3Var.setHandlesColor(ave.v0(null, ave.gg, false));
            invalidate();
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
