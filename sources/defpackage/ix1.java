package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ix1 extends FrameLayout {
    public final hx1 a;
    public final aw5 b;
    public View c;
    public int d;
    public boolean e;

    public ix1(Context context, aw5 aw5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = aw5Var;
        hx1 hx1Var = new hx1(this, bundle);
        this.a = hx1Var;
        hx1Var.vb = true;
    }

    public void a() {
        int i;
        hx1 hx1Var = this.a;
        if (hx1Var.onFragmentCreate()) {
            this.c = hx1Var.fragmentView;
            hx1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = hx1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    hx1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            xs1 xs1Var = hx1Var.D0;
            if (xs1Var != null && (i = this.d) != 0) {
                xs1Var.setPadding(0, i, 0, 0);
            }
            hx1Var.Ka();
            addView(this.c, zdf.c(-1.0f, -1));
            if (this.e) {
                hx1Var.onResume();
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
