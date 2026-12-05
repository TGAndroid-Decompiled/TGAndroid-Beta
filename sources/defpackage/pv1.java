package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class pv1 extends TextView implements evb {
    public final fg0 a;
    public int b;
    public boolean c;
    public final bw1 d;

    public pv1(bw1 bw1Var, Activity activity) {
        super(activity);
        this.d = bw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        jwb.X(this, lvb.Ji, bw1Var.getResourceProvider());
        int themedColor = bw1Var.getThemedColor(lvb.Fi);
        this.b = themedColor;
        fg0 e = dvb.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(pl.o());
        setGravity(17);
        setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (pl.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(lvb.Fi);
            if (themedColor != this.b || this.c != lvb.I.o()) {
                Drawable background = getBackground();
                fg0 fg0Var = this.a;
                if (background == fg0Var) {
                    this.c = lvb.I.o();
                    lvb.F1(fg0Var, themedColor, false);
                    lvb.F1(fg0Var, dvb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
