package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class qu1 extends TextView implements hqb {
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
        nrb.X(this, pqb.Ji, cv1Var.getResourceProvider());
        int themedColor = cv1Var.getThemedColor(pqb.Fi);
        this.b = themedColor;
        hf0 e = gqb.e(themedColor, 16.0f);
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
            int themedColor = this.d.getThemedColor(pqb.Fi);
            if (themedColor != this.b || this.c != pqb.I.o()) {
                Drawable background = getBackground();
                hf0 hf0Var = this.a;
                if (background == hf0Var) {
                    this.c = pqb.I.o();
                    pqb.F1(hf0Var, themedColor, false);
                    pqb.F1(hf0Var, gqb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
