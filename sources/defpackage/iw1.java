package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class iw1 extends FrameLayout {
    public final hw1 a;
    public final tr5 b;
    public View c;
    public int d;
    public boolean e;

    public iw1(Context context, tr5 tr5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = tr5Var;
        hw1 hw1Var = new hw1(this, bundle);
        this.a = hw1Var;
        hw1Var.tb = true;
    }

    public void a() {
        int i;
        hw1 hw1Var = this.a;
        if (hw1Var.onFragmentCreate()) {
            this.c = hw1Var.fragmentView;
            hw1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = hw1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    hw1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            yr1 yr1Var = hw1Var.B0;
            if (yr1Var != null && (i = this.d) != 0) {
                yr1Var.setPadding(0, i, 0, 0);
            }
            hw1Var.Fa();
            addView(this.c, o6f.c(-1.0f, -1));
            if (this.e) {
                hw1Var.onResume();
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
