package defpackage;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
public final class ks1 implements LayoutTransition.TransitionListener {
    public gc a;
    public int b;
    public final t6 c;
    public final wu1 d;

    public ks1(wu1 wu1Var, t6 t6Var) {
        this.d = wu1Var;
        this.c = t6Var;
    }

    @Override
    public final void endTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        int i2 = this.b - 1;
        this.b = i2;
        if (i2 == 0 && this.a != null) {
            this.c.getViewTreeObserver().removeOnPreDrawListener(this.a);
            this.a = null;
        }
    }

    @Override
    public final void startTransition(LayoutTransition layoutTransition, ViewGroup viewGroup, View view, int i) {
        if (this.b == 0 && this.a == null) {
            this.a = new gc(this, (byte) 3);
            this.c.getViewTreeObserver().addOnPreDrawListener(this.a);
        }
        this.b++;
    }
}
