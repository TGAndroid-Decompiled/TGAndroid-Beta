package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class cv1 extends TextView implements ssb {
    public final rf0 a;
    public int b;
    public boolean c;
    public final ov1 d;

    public cv1(ov1 ov1Var, Activity activity) {
        super(activity);
        this.d = ov1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        xtb.X(this, zsb.Ji, ov1Var.getResourceProvider());
        int themedColor = ov1Var.getThemedColor(zsb.Fi);
        this.b = themedColor;
        rf0 e = rsb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(gl.o());
        setGravity(17);
        setPadding(gl.M(14.0f), 0, gl.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (gl.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(zsb.Fi);
            if (themedColor != this.b || this.c != zsb.I.o()) {
                Drawable background = getBackground();
                rf0 rf0Var = this.a;
                if (background == rf0Var) {
                    this.c = zsb.I.o();
                    zsb.F1(rf0Var, themedColor, false);
                    zsb.F1(rf0Var, rsb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
