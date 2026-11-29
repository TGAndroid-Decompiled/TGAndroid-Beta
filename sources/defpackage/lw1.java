package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class lw1 extends FrameLayout {
    public zd a;
    public jw1 b;
    public boolean c;

    public final void a(jw1 jw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = jw1Var;
            jw1Var.setVisibility(8);
            addView(jw1Var, layoutParams);
        }
    }

    public final void b(zd zdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = zdVar;
            addView(zdVar, layoutParams);
        }
    }

    public jw1 getEditView() {
        return this.b;
    }

    public View getReplyView() {
        return this.a;
    }

    public void setEditMode(boolean z) {
        int i;
        this.c = z;
        zd zdVar = this.a;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        zdVar.setVisibility(i);
        jw1 jw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        jw1Var.setVisibility(i2);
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
