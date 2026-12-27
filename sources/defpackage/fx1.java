package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class fx1 extends TextView implements hrd {
    public final e4a a;
    public int b;
    public boolean c;
    public final rx1 d;

    public fx1(rx1 rx1Var, Activity activity) {
        super(activity);
        this.d = rx1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        qsd.X(this, ord.Bi, rx1Var.getResourceProvider());
        int themedColor = rx1Var.getThemedColor(ord.xi);
        this.b = themedColor;
        e4a e = grd.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(an.o());
        setGravity(17);
        setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (an.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(ord.xi);
            if (themedColor != this.b || this.c != ord.I.o()) {
                Drawable background = getBackground();
                e4a e4aVar = this.a;
                if (background == e4aVar) {
                    this.c = ord.I.o();
                    ord.G1(e4aVar, themedColor, false);
                    ord.G1(e4aVar, grd.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
