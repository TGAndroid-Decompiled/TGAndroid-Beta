package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class nv1 extends TextView implements h0c {
    public final tx9 a;
    public int b;
    public boolean c;
    public final zv1 d;

    public nv1(zv1 zv1Var, Activity activity) {
        super(activity);
        this.d = zv1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        r1c.X(this, p0c.Bi, zv1Var.getResourceProvider());
        int themedColor = zv1Var.getThemedColor(p0c.xi);
        this.b = themedColor;
        tx9 e = g0c.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(bm.o());
        setGravity(17);
        setPadding(bm.M(14.0f), 0, bm.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (bm.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(p0c.xi);
            if (themedColor != this.b || this.c != p0c.I.o()) {
                Drawable background = getBackground();
                tx9 tx9Var = this.a;
                if (background == tx9Var) {
                    this.c = p0c.I.o();
                    p0c.F1(tx9Var, themedColor, false);
                    p0c.F1(tx9Var, g0c.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
