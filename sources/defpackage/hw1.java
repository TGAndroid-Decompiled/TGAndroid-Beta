package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class hw1 extends FrameLayout {
    public final gw1 a;
    public final qm5 b;
    public View c;
    public int d;
    public boolean e;

    public hw1(Context context, qm5 qm5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = qm5Var;
        gw1 gw1Var = new gw1(this, bundle);
        this.a = gw1Var;
        gw1Var.nb = true;
    }

    public void a() {
        int i;
        gw1 gw1Var = this.a;
        if (gw1Var.onFragmentCreate()) {
            this.c = gw1Var.fragmentView;
            gw1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = gw1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    gw1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            wr1 wr1Var = gw1Var.A0;
            if (wr1Var != null && (i = this.d) != 0) {
                wr1Var.setPadding(0, i, 0, 0);
            }
            gw1Var.Ha();
            addView(this.c, dve.c(-1.0f, -1));
            if (this.e) {
                gw1Var.onResume();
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
