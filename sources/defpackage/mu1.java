package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class mu1 extends TextView implements tue {
    public final rq9 a;
    public int b;
    public boolean c;
    public final wu1 d;

    public mu1(wu1 wu1Var, Activity activity) {
        super(activity);
        this.d = wu1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        bwe.X(this, ave.Bi, wu1Var.getResourceProvider());
        int themedColor = wu1Var.getThemedColor(ave.xi);
        this.b = themedColor;
        rq9 e = sue.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(pm.o());
        setGravity(17);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (pm.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(ave.xi);
            if (themedColor != this.b || this.c != ave.I.o()) {
                Drawable background = getBackground();
                rq9 rq9Var = this.a;
                if (background == rq9Var) {
                    this.c = ave.I.o();
                    ave.G1(rq9Var, themedColor, false);
                    ave.G1(rq9Var, sue.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
