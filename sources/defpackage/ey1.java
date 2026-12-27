package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class ey1 extends FrameLayout {
    public me a;
    public cy1 b;
    public boolean c;

    public final void a(cy1 cy1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = cy1Var;
            cy1Var.setVisibility(8);
            addView(cy1Var, layoutParams);
        }
    }

    public final void b(me meVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = meVar;
            addView(meVar, layoutParams);
        }
    }

    public cy1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        me meVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        meVar.setVisibility(i);
        cy1 cy1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        cy1Var.setVisibility(i2);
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
