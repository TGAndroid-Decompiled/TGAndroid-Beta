package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class ov1 extends FrameLayout {
    public zc a;
    public mv1 b;
    public boolean c;

    public final void a(mv1 mv1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = mv1Var;
            mv1Var.setVisibility(8);
            addView(mv1Var, layoutParams);
        }
    }

    public final void b(zc zcVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = zcVar;
            addView(zcVar, layoutParams);
        }
    }

    public mv1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        zc zcVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        zcVar.setVisibility(i);
        mv1 mv1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        mv1Var.setVisibility(i2);
    }

    public void setEditSuggestionMode(boolean z) {
        setEditMode(z);
        if (z) {
            this.a.setVisibility(0);
        }
        this.b.a[0].setOnlyIconMode(z);
        this.b.a[1].setOnlyIconMode(z);
    }
}
