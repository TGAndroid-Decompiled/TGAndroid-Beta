package defpackage;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
public final class oaf extends vb9 {
    public Context c;
    public View d;
    public int e;
    public u98 f;
    public View h;
    public boolean n;

    public final void D(View view) {
        this.h = null;
        if (this.d != view) {
            if (this.f != null && view != null) {
                ViewParent parent = view.getParent();
                u98 u98Var = this.f;
                if (parent == u98Var) {
                    if (u98Var.getItemAnimator() != null) {
                        this.f.getItemAnimator().g();
                    }
                    ViewParent parent2 = view.getParent();
                    u98 u98Var2 = this.f;
                    if (parent2 == u98Var2) {
                        this.h = view;
                        if (!this.n) {
                            this.n = true;
                            u98Var2.postOnAnimation(new u8f(this, (byte) 3));
                            return;
                        }
                        return;
                    }
                }
            }
            this.e++;
            this.d = view;
            g(1);
        }
    }

    @Override
    public final int b() {
        return 2;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 0;
        }
        return this.e;
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        if (i == 0) {
            return new rc9(new txe(this.c, (byte) 1));
        }
        return new rc9(this.d);
    }
}
