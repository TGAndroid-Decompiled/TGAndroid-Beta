package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class uv1 extends TextView implements kvb {
    public final kg0 a;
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
        qwb.X(this, svb.Hi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(svb.Di);
        this.b = themedColor;
        kg0 e = jvb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(ul.o());
        setGravity(17);
        setPadding(ul.M(14.0f), 0, ul.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (ul.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(svb.Di);
            if (themedColor != this.b || this.c != svb.I.o()) {
                Drawable background = getBackground();
                kg0 kg0Var = this.a;
                if (background == kg0Var) {
                    this.c = svb.I.o();
                    svb.H1(kg0Var, themedColor, false);
                    svb.H1(kg0Var, jvb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
