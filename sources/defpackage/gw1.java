package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class gw1 extends FrameLayout {
    public final vh1 a;
    public final jr5 b;
    public View c;
    public int d;
    public boolean e;

    public gw1(Context context, jr5 jr5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = jr5Var;
        vh1 vh1Var = new vh1(this, bundle);
        this.a = vh1Var;
        vh1Var.yb = true;
    }

    public void a() {
        int i;
        vh1 vh1Var = this.a;
        if (vh1Var.onFragmentCreate()) {
            this.c = vh1Var.fragmentView;
            vh1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = vh1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    vh1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            cs1 cs1Var = vh1Var.E0;
            if (cs1Var != null && (i = this.d) != 0) {
                cs1Var.setPadding(0, i, 0, 0);
            }
            vh1Var.Ra();
            addView(this.c, nqh.c(-1.0f, -1));
            if (this.e) {
                vh1Var.onResume();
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
