package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class uv1 extends TextView implements xxb {
    public final xv9 a;
    public int b;
    public boolean c;
    public final gw1 d;

    public uv1(gw1 gw1Var, Activity activity) {
        super(activity);
        this.d = gw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        gzb.X(this, eyb.Bi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(eyb.xi);
        this.b = themedColor;
        xv9 e = wxb.e(themedColor, 16.0f);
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
            int themedColor = this.d.getThemedColor(eyb.xi);
            if (themedColor != this.b || this.c != eyb.I.o()) {
                Drawable background = getBackground();
                xv9 xv9Var = this.a;
                if (background == xv9Var) {
                    this.c = eyb.I.o();
                    eyb.F1(xv9Var, themedColor, false);
                    eyb.F1(xv9Var, wxb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
