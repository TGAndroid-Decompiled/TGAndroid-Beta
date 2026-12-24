package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class hy1 extends FrameLayout {
    public final gy1 a;
    public final hx5 b;
    public View c;
    public int d;
    public boolean e;

    public hy1(Context context, hx5 hx5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = hx5Var;
        gy1 gy1Var = new gy1(this, bundle);
        this.a = gy1Var;
        gy1Var.xb = true;
    }

    public void a() {
        int i;
        gy1 gy1Var = this.a;
        if (gy1Var.onFragmentCreate()) {
            this.c = gy1Var.fragmentView;
            gy1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = gy1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    gy1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            vt1 vt1Var = gy1Var.E0;
            if (vt1Var != null && (i = this.d) != 0) {
                vt1Var.setPadding(0, i, 0, 0);
            }
            gy1Var.Na();
            addView(this.c, mgf.c(-1.0f, -1));
            if (this.e) {
                gy1Var.onResume();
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
