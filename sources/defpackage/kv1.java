package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class kv1 extends FrameLayout {
    public final jv1 a;
    public final zm5 b;
    public View c;
    public int d;
    public boolean e;

    public kv1(Context context, zm5 zm5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = zm5Var;
        jv1 jv1Var = new jv1(this, bundle);
        this.a = jv1Var;
        jv1Var.ob = true;
    }

    public void a() {
        int i;
        jv1 jv1Var = this.a;
        if (jv1Var.onFragmentCreate()) {
            this.c = jv1Var.fragmentView;
            jv1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = jv1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    jv1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            yq1 yq1Var = jv1Var.A0;
            if (yq1Var != null && (i = this.d) != 0) {
                yq1Var.setPadding(0, i, 0, 0);
            }
            jv1Var.Fa();
            addView(this.c, rwe.c(-1.0f, -1));
            if (this.e) {
                jv1Var.onResume();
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
