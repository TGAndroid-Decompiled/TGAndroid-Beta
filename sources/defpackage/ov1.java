package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import java.util.HashSet;
public final class ov1 extends TextView implements tie {
    public final wu9 a;
    public int b;
    public boolean c;
    public final yv1 d;

    public ov1(yv1 yv1Var, Activity activity) {
        super(activity);
        this.d = yv1Var;
        setSingleLine(true);
        setLines(1);
        setMaxLines(1);
        setEllipsize(TextUtils.TruncateAt.END);
        cke.X(this, aje.Bi, yv1Var.getResourceProvider());
        int themedColor = yv1Var.getThemedColor(aje.xi);
        this.b = themedColor;
        wu9 e = sie.e(themedColor, 16.0f);
        this.a = e;
        setBackground(e);
        setTextSize(1, 14.0f);
        setTypeface(nm.o());
        setGravity(17);
        setPadding(nm.M(14.0f), 0, nm.M(14.0f), 0);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(Math.min(View.MeasureSpec.getSize(i), (int) (nm.q.x * 0.45f)), Integer.MIN_VALUE), i2);
    }

    @Override
    public final void updateColors() {
        try {
            int themedColor = this.d.getThemedColor(aje.xi);
            if (themedColor != this.b || this.c != aje.I.o()) {
                Drawable background = getBackground();
                wu9 wu9Var = this.a;
                if (background == wu9Var) {
                    this.c = aje.I.o();
                    aje.G1(wu9Var, themedColor, false);
                    aje.G1(wu9Var, sie.b(themedColor), true);
                    this.b = themedColor;
                    invalidate();
                }
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
