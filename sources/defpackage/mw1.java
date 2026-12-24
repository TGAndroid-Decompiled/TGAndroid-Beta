package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class mw1 extends FrameLayout {
    public kd a;
    public kw1 b;
    public boolean c;

    public final void a(kw1 kw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = kw1Var;
            kw1Var.setVisibility(8);
            addView(kw1Var, layoutParams);
        }
    }

    public final void b(kd kdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = kdVar;
            addView(kdVar, layoutParams);
        }
    }

    public kw1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        kd kdVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        kdVar.setVisibility(i);
        kw1 kw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        kw1Var.setVisibility(i2);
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
