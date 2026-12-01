package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class aw1 extends FrameLayout {
    public yc a;
    public yv1 b;
    public boolean c;

    public final void a(yv1 yv1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = yv1Var;
            yv1Var.setVisibility(8);
            addView(yv1Var, layoutParams);
        }
    }

    public final void b(yc ycVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = ycVar;
            addView(ycVar, layoutParams);
        }
    }

    public yv1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        yc ycVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        ycVar.setVisibility(i);
        yv1 yv1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        yv1Var.setVisibility(i2);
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
