package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
public abstract class pw1 extends FrameLayout {
    public final ow1 a;
    public final dr5 b;
    public View c;
    public int d;
    public boolean e;

    public pw1(Context context, dr5 dr5Var, Bundle bundle) {
        super(context);
        this.e = true;
        this.b = dr5Var;
        ow1 ow1Var = new ow1(this, bundle);
        this.a = ow1Var;
        ow1Var.rb = true;
    }

    public void a() {
        int i;
        ow1 ow1Var = this.a;
        if (ow1Var.onFragmentCreate()) {
            this.c = ow1Var.fragmentView;
            ow1Var.setParentLayout(this.b);
            View view = this.c;
            if (view == null) {
                this.c = ow1Var.createView(getContext());
            } else {
                ViewGroup viewGroup = (ViewGroup) view.getParent();
                if (viewGroup != null) {
                    ow1Var.onRemoveFromParent();
                    viewGroup.removeView(this.c);
                }
            }
            es1 es1Var = ow1Var.A0;
            if (es1Var != null && (i = this.d) != 0) {
                es1Var.setPadding(0, i, 0, 0);
            }
            ow1Var.Da();
            addView(this.c, x2f.c(-1.0f, -1));
            if (this.e) {
                ow1Var.onResume();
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
