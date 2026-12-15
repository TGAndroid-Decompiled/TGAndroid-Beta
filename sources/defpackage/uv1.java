package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class uv1 extends TextView implements zxb {
    public final zv9 a;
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
        izb.X(this, gyb.Bi, gw1Var.getResourceProvider());
        int themedColor = gw1Var.getThemedColor(gyb.xi);
        this.b = themedColor;
        zv9 e = yxb.e(themedColor, 16.0f);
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
            int themedColor = this.d.getThemedColor(gyb.xi);
            if (themedColor != this.b || this.c != gyb.I.o()) {
                Drawable background = getBackground();
                zv9 zv9Var = this.a;
                if (background == zv9Var) {
                    this.c = gyb.I.o();
                    gyb.F1(zv9Var, themedColor, false);
                    gyb.F1(zv9Var, yxb.b(themedColor), true);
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
