package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
public abstract class rg0 extends ViewGroup {
    public boolean a;
    public og0 b;
    public int c;
    public p1 d;

    public rg0(Context context) {
        super(context);
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        setWillNotDraw(false);
        setFocusable(true);
        setHapticFeedbackEnabled(true);
    }

    public static float q(Drawable drawable, float f, float f2, float f3) {
        float intrinsicWidth = (drawable.getIntrinsicWidth() * f3) / drawable.getIntrinsicHeight();
        int i = (int) f;
        int i2 = (int) f2;
        drawable.setBounds(i, i2, ((int) intrinsicWidth) + i, ((int) f3) + i2);
        return intrinsicWidth;
    }

    public static void r(int i, int i2, Drawable drawable) {
        drawable.setBounds(i, i2, drawable.getIntrinsicWidth() + i, drawable.getIntrinsicHeight() + i2);
    }

    public static void s(Drawable drawable, float f, float f2) {
        int i = (int) f;
        int i2 = (int) f2;
        drawable.setBounds(i, i2, drawable.getIntrinsicWidth() + i, drawable.getIntrinsicHeight() + i2);
    }

    public int getBoundsLeft() {
        return 0;
    }

    public int getBoundsRight() {
        return getWidth();
    }

    @Override
    public final boolean hasOverlappingRendering() {
        return false;
    }

    public final void n() {
        this.a = false;
        og0 og0Var = this.b;
        if (og0Var != null) {
            removeCallbacks(og0Var);
        }
        p1 p1Var = this.d;
        if (p1Var != null) {
            removeCallbacks(p1Var);
        }
    }

    public void o() {
        super.invalidate();
    }

    public boolean p() {
        return true;
    }

    public final void u() {
        if (this.a) {
            return;
        }
        this.a = true;
        p1 p1Var = this.d;
        if (p1Var == null) {
            p1Var = new p1(this, (byte) 8);
            this.d = p1Var;
        }
        postDelayed(p1Var, ViewConfiguration.getTapTimeout());
    }
}
