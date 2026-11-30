package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class qu1 extends TextView implements qrb {
    public final hf0 a;
    public int b;
    public boolean c;
    public final cv1 d;

    public qu1(cv1 cv1Var, Activity activity) {
        super(activity);
        this.d = cv1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        vsb.X(this, xrb.Ji, cv1Var.getResourceProvider());
        int themedColor = cv1Var.getThemedColor(xrb.Fi);
        this.b = themedColor;
        hf0 e = prb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(hl.o());
        setGravity(17);
        setPadding(hl.M(14.0f), 0, hl.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (hl.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(xrb.Fi);
            if (themedColor != this.b || this.c != xrb.I.o()) {
                Drawable background = getBackground();
                hf0 hf0Var = this.a;
                if (background == hf0Var) {
                    this.c = xrb.I.o();
                    xrb.F1(hf0Var, themedColor, false);
                    xrb.F1(hf0Var, prb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            ed4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
