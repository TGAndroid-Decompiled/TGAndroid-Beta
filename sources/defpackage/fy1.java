package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class fy1 extends FrameLayout {
    public final ey1 a;
    public final dx5 b;
    public View c;
    public int d;
    public boolean e;

    public fy1(Context context, dx5 dx5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = dx5Var;
        ey1 ey1Var = new ey1(this, bundle);
        this.a = ey1Var;
        ey1Var.xb = true;
    }

    public void a() {
        int i;
        ey1 ey1Var = this.a;
        if (ey1Var.onFragmentCreate()) {
            this.c = ey1Var.fragmentView;
            ey1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = ey1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    ey1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            tt1 tt1Var = ey1Var.E0;
            if (tt1Var != null && (i = this.d) != 0) {
                tt1Var.setPadding(0, i, 0, 0);
            }
            ey1Var.Oa();
            addView(this.c, eff.c(-1.0f, -1));
            if (this.e) {
                ey1Var.onResume();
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
