package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class gw1 extends FrameLayout {
    public final wh1 a;
    public final lr5 b;
    public View c;
    public int d;
    public boolean e;

    public gw1(Context context, lr5 lr5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = lr5Var;
        wh1 wh1Var = new wh1(this, bundle);
        this.a = wh1Var;
        wh1Var.yb = true;
    }

    public void a() {
        int i;
        wh1 wh1Var = this.a;
        if (wh1Var.onFragmentCreate()) {
            this.c = wh1Var.fragmentView;
            wh1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = wh1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    wh1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            es1 es1Var = wh1Var.E0;
            if (es1Var != null && (i = this.d) != 0) {
                es1Var.setPadding(0, i, 0, 0);
            }
            wh1Var.Ra();
            addView(this.c, euh.c(-1.0f, -1));
            if (this.e) {
                wh1Var.onResume();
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
