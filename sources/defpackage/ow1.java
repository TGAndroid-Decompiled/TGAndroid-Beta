package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ow1 extends FrameLayout {
    public final nw1 a;
    public final fp5 b;
    public View c;
    public int d;
    public boolean e;

    public ow1(Context context, fp5 fp5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = fp5Var;
        nw1 nw1Var = new nw1(this, bundle);
        this.a = nw1Var;
        nw1Var.ob = true;
    }

    public void a() {
        int i;
        nw1 nw1Var = this.a;
        if (nw1Var.onFragmentCreate()) {
            this.c = nw1Var.fragmentView;
            nw1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = nw1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    nw1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            cs1 cs1Var = nw1Var.A0;
            if (cs1Var != null && (i = this.d) != 0) {
                cs1Var.setPadding(0, i, 0, 0);
            }
            nw1Var.Ga();
            addView(this.c, n0f.c(-1.0f, -1));
            if (this.e) {
                nw1Var.onResume();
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
