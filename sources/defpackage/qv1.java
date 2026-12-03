package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class qv1 extends TextView implements ptb {
    public final fg0 a;
    public int b;
    public boolean c;
    public final cw1 d;

    public qv1(cw1 cw1Var, Activity activity) {
        super(activity);
        this.d = cw1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        uub.X(this, wtb.Ji, cw1Var.getResourceProvider());
        int themedColor = cw1Var.getThemedColor(wtb.Fi);
        this.b = themedColor;
        fg0 e = otb.e(themedColor, 16.0f);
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
            int themedColor = this.d.getThemedColor(wtb.Fi);
            if (themedColor != this.b || this.c != wtb.I.o()) {
                Drawable background = getBackground();
                fg0 fg0Var = this.a;
                if (background == fg0Var) {
                    this.c = wtb.I.o();
                    wtb.F1(fg0Var, themedColor, false);
                    wtb.F1(fg0Var, otb.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            ve4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
