package defpackage;

import android.view.View;
import android.widget.FrameLayout;
public abstract class ow1 extends FrameLayout {
    public hd a;
    public mw1 b;
    public boolean c;

    public final void a(mw1 mw1Var, FrameLayout.LayoutParams layoutParams) {
        if (this.b == null) {
            this.b = mw1Var;
            mw1Var.setVisibility(8);
            addView(mw1Var, layoutParams);
        }
    }

    public final void b(hd hdVar, FrameLayout.LayoutParams layoutParams) {
        if (this.a == null) {
            this.a = hdVar;
            addView(hdVar, layoutParams);
        }
    }

    public mw1 getEditView() {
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
        mw1 mw1Var = this.b;
        if (!z) {
            i2 = 8;
        }
        mw1Var.setVisibility(i2);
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
