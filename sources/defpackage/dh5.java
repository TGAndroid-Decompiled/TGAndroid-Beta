package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
public final class dh5 extends LinearLayout implements otb {
    public final zv3 a;
    public boolean b;
    public int c;
    public ii4 d;
    public String e;
    public final ch5 f;
    public final gh5 h;

    public dh5(gh5 gh5Var, Context context) {
        super(context);
        this.h = gh5Var;
        this.f = new ch5(this);
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        uub.X(textView, wtb.j5, null);
        textView.setText("t.me/addemoji/");
        zv3 zv3Var = new zv3(context, null);
        this.a = zv3Var;
        zv3Var.setLines(1);
        zv3Var.setSingleLine(true);
        zv3Var.setInputType(16384);
        zv3Var.setTextSize(1, 16.0f);
        uub.X(zv3Var, wtb.Le, null);
        uub.G(zv3Var, wtb.Yc, null);
        uub.C(zv3Var, wtb.lg, null);
        int i = wtb.Me;
        uub.l(zv3Var, 34, i, null);
        uub.D(zv3Var, i, null);
        uub.l(zv3Var, 30, wtb.Ne, null);
        uub.l(zv3Var, 36, wtb.mg, null);
        zv3Var.setBackground(null);
        zv3Var.setHint(of6.M0(2131754426, null));
        addView(textView, sye.t(-2, -2, 16, 20, 0, 0, 0));
        addView(zv3Var, sye.t(-1, -2, 16, -4, 0, 0, 0));
        uub.h(wtb.d6, null, this);
        setPadding(0, ol.M(5.0f), 0, ol.M(5.0f));
        setWillNotDraw(false);
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.b) {
            canvas.drawLine(ol.M(20.0f), getHeight() - 1, getWidth() - getPaddingRight(), getHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void updateColors() {
        zv3 zv3Var = this.a;
        try {
            zv3Var.setHintColor(wtb.w0(null, wtb.Me, false));
            zv3Var.setCursorColor(wtb.w0(null, wtb.Ne, false));
            zv3Var.setHandlesColor(wtb.w0(null, wtb.mg, false));
            invalidate();
        } catch (Exception e) {
            ue4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
