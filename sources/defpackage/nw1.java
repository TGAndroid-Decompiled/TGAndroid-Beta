package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class nw1 extends FrameLayout {
    public hd a;
    public lw1 b;
    public boolean c;

    public final void a(lw1 lw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = lw1Var;
            lw1Var.setVisibility(8);
            addView(lw1Var, layoutParams);
        }
    }

    public final void b(hd hdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = hdVar;
            addView(hdVar, layoutParams);
        }
    }

    public lw1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        hd hdVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        hdVar.setVisibility(i);
        lw1 lw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        lw1Var.setVisibility(i2);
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
