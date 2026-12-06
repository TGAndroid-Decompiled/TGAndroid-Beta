package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class sw1 extends FrameLayout {
    public ld a;
    public qw1 b;
    public boolean c;

    public final void a(qw1 qw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = qw1Var;
            qw1Var.setVisibility(8);
            addView(qw1Var, layoutParams);
        }
    }

    public final void b(ld ldVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = ldVar;
            addView(ldVar, layoutParams);
        }
    }

    public qw1 getEditView() {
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
        qw1 qw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        qw1Var.setVisibility(i2);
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
