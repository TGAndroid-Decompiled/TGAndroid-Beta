package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
public abstract class ai0 extends ViewGroup {
    public boolean a;
    public yh0 b;
    public int c;
    public o1 d;

    public ai0(Context context) {
        super(context);
        this.a = false;
        this.b = null;
        this.c = 0;
        this.d = null;
        setWillNotDraw(false);
        setFocusable(true);
        setHapticFeedbackEnabled(true);
    }

    public static float m(Drawable drawable, float f, float f2, float f3) {
        float intrinsicWidth = (drawable.getIntrinsicWidth() * f3) / drawable.getIntrinsicHeight();
        int i = (int) f;
        int i2 = (int) f2;
        drawable.setBounds(i, i2, ((int) intrinsicWidth) + i, ((int) f3) + i2);
        return intrinsicWidth;
    }

    public static void o(int i, int i2, Drawable drawable) {
        drawable.setBounds(i, i2, drawable.getIntrinsicWidth() + i, drawable.getIntrinsicHeight() + i2);
    }

    public static void p(Drawable drawable, float f, float f2) {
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

    public final void k() {
        this.a = false;
        yh0 yh0Var = this.b;
        if (yh0Var != null) {
            removeCallbacks(yh0Var);
        }
        o1 o1Var = this.d;
        if (o1Var != null) {
            removeCallbacks(o1Var);
        }
    }

    public boolean l() {
        return true;
    }

    public final void q() {
        if (this.a) {
            return;
        }
        this.a = true;
        o1 o1Var = this.d;
        if (o1Var == null) {
            o1Var = new o1(this, (byte) 8);
            this.d = o1Var;
        }
        postDelayed(o1Var, ViewConfiguration.getTapTimeout());
    }
}
