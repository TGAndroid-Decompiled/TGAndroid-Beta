package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ev1 extends FrameLayout {
    public final hh1 a;
    public final fo5 b;
    public View c;
    public int d;
    public boolean e;

    public ev1(Context context, fo5 fo5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = fo5Var;
        hh1 hh1Var = new hh1(this, bundle);
        this.a = hh1Var;
        hh1Var.yb = true;
    }

    public void a() {
        int i;
        hh1 hh1Var = this.a;
        if (hh1Var.onFragmentCreate()) {
            this.c = hh1Var.fragmentView;
            hh1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = hh1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    hh1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            jr1 jr1Var = hh1Var.E0;
            if (jr1Var != null && (i = this.d) != 0) {
                jr1Var.setPadding(0, i, 0, 0);
            }
            hh1Var.Ra();
            addView(this.c, g2i.c(-1.0f, -1));
            if (this.e) {
                hh1Var.onResume();
            }
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        a();
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    public void setTopPadding(int i) {
        this.d = i;
    }

    public void b(boolean z) {
    }
}
