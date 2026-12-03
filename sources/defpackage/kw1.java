package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class kw1 extends FrameLayout {
    public final jw1 a;
    public final so5 b;
    public View c;
    public int d;
    public boolean e;

    public kw1(Context context, so5 so5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = so5Var;
        jw1 jw1Var = new jw1(this, bundle);
        this.a = jw1Var;
        jw1Var.ob = true;
    }

    public void a() {
        int i;
        jw1 jw1Var = this.a;
        if (jw1Var.onFragmentCreate()) {
            this.c = jw1Var.fragmentView;
            jw1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = jw1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    jw1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            xr1 xr1Var = jw1Var.A0;
            if (xr1Var != null && (i = this.d) != 0) {
                xr1Var.setPadding(0, i, 0, 0);
            }
            jw1Var.Ga();
            addView(this.c, sye.c(-1.0f, -1));
            if (this.e) {
                jw1Var.onResume();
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
