package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class sw1 extends FrameLayout {
    public final rw1 a;
    public final jq5 b;
    public View c;
    public int d;
    public boolean e;

    public sw1(Context context, jq5 jq5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = jq5Var;
        rw1 rw1Var = new rw1(this, bundle);
        this.a = rw1Var;
        rw1Var.ob = true;
    }

    public void a() {
        int i;
        rw1 rw1Var = this.a;
        if (rw1Var.onFragmentCreate()) {
            this.c = rw1Var.fragmentView;
            rw1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = rw1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    rw1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            hs1 hs1Var = rw1Var.A0;
            if (hs1Var != null && (i = this.d) != 0) {
                hs1Var.setPadding(0, i, 0, 0);
            }
            rw1Var.Ga();
            addView(this.c, k1f.c(-1.0f, -1));
            if (this.e) {
                rw1Var.onResume();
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
