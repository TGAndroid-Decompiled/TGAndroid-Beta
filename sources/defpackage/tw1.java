package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class tw1 extends FrameLayout {
    public jd a;
    public rw1 b;
    public boolean c;

    public final void a(rw1 rw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = rw1Var;
            rw1Var.setVisibility(8);
            addView(rw1Var, layoutParams);
        }
    }

    public final void b(jd jdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = jdVar;
            addView(jdVar, layoutParams);
        }
    }

    public rw1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        jd jdVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        jdVar.setVisibility(i);
        rw1 rw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        rw1Var.setVisibility(i2);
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
