package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class nv1 extends TextView implements tqb {
    public final hg0 a;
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
        asb.X(this, brb.Ji, zv1Var.getResourceProvider());
        int themedColor = zv1Var.getThemedColor(brb.Fi);
        this.b = themedColor;
        hg0 e = sqb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(hm.o());
        setGravity(17);
        setPadding(hm.L(14.0f), 0, hm.L(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (hm.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(brb.Fi);
            if (themedColor != this.b || this.c != brb.I.o()) {
                Drawable background = getBackground();
                hg0 hg0Var = this.a;
                if (background == hg0Var) {
                    this.c = brb.I.o();
                    brb.F1(hg0Var, themedColor, false);
                    brb.F1(hg0Var, sqb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            fd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
