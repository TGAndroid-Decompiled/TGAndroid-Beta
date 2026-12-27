package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class ay1 extends FrameLayout {
    public final zx1 a;
    public final yw5 b;
    public View c;
    public int d;
    public boolean e;

    public ay1(Context context, yw5 yw5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = yw5Var;
        zx1 zx1Var = new zx1(this, bundle);
        this.a = zx1Var;
        zx1Var.yb = true;
    }

    public void a() {
        int i;
        zx1 zx1Var = this.a;
        if (zx1Var.onFragmentCreate()) {
            this.c = zx1Var.fragmentView;
            zx1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = zx1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    zx1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            pt1 pt1Var = zx1Var.E0;
            if (pt1Var != null && (i = this.d) != 0) {
                pt1Var.setPadding(0, i, 0, 0);
            }
            zx1Var.Ra();
            addView(this.c, tzg.c(-1.0f, -1));
            if (this.e) {
                zx1Var.onResume();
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
