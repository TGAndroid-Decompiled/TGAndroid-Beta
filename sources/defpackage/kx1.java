package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class kx1 extends TextView implements w6c {
    public final k3a a;
    public int b;
    public boolean c;
    public final wx1 d;

    public kx1(wx1 wx1Var, Activity activity) {
        super(activity);
        this.d = wx1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        f8c.X(this, d7c.Bi, wx1Var.getResourceProvider());
        int themedColor = wx1Var.getThemedColor(d7c.xi);
        this.b = themedColor;
        k3a e = v6c.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(cn.o());
        setGravity(17);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (cn.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(d7c.xi);
            if (themedColor != this.b || this.c != d7c.I.o()) {
                Drawable background = getBackground();
                k3a k3aVar = this.a;
                if (background == k3aVar) {
                    this.c = d7c.I.o();
                    d7c.G1(k3aVar, themedColor, false);
                    d7c.G1(k3aVar, v6c.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
