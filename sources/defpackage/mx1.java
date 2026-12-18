package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class mx1 extends FrameLayout {
    public ld a;
    public kx1 b;
    public boolean c;

    public final void a(kx1 kx1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = kx1Var;
            kx1Var.setVisibility(8);
            addView(kx1Var, layoutParams);
        }
    }

    public final void b(ld ldVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = ldVar;
            addView(ldVar, layoutParams);
        }
    }

    public kx1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        ld ldVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        ldVar.setVisibility(i);
        kx1 kx1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        kx1Var.setVisibility(i2);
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
