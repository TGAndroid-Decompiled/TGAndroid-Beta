package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class hra extends r7 {
    public final gra C0;
    public boolean D0;
    public n7 E0;
    public boolean F0;
    public boolean G0;

    public hra(Context context, gra graVar, int i, int i2, boolean z, rtb rtbVar) {
        super(context, null, i, i2, z, rtbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = graVar;
        setDelegate(new era(graVar));
    }

    @Override
    public final void F() {
        n7 n7Var = this.E0;
        if (n7Var != null) {
            n7Var.k(getSearchField());
        }
    }

    @Override
    public final void G(boolean z) {
        this.C0.a.V(z, true);
    }

    @Override
    public final r7 K(n7 n7Var) {
        this.E0 = n7Var;
        return this;
    }

    @Override
    public final r7 M() {
        N();
        return this;
    }

    @Override
    public final r7 N() {
        this.D0 = true;
        this.C0.a.setSearchItem(this);
        return this;
    }

    @Override
    public final void P(CharSequence charSequence, boolean z) {
        this.C0.a.setSearchFieldText(charSequence);
    }

    @Override
    public final boolean T(boolean z) {
        ara araVar = this.C0.a;
        if (araVar.N) {
            araVar.w(z);
            return false;
        }
        return araVar.V(z, true);
    }

    public final void X() {
        if (!this.F0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.F0;
        gra graVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                graVar.f = true;
                graVar.requestLayout();
                return;
            } else if (z && getVisibility() != 0) {
                super.setVisibility(0);
                return;
            } else {
                return;
            }
        }
        this.F0 = z;
        if (z) {
            setEnabled(this.G0);
            super.setVisibility(0);
        } else {
            this.G0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !graVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !graVar.a.O()) {
            graVar.f = true;
        }
        graVar.requestLayout();
    }

    public gra getParentMenu() {
        return this.C0;
    }

    @Override
    public EditTextBoldCursor getSearchField() {
        return this.C0.a.getSearchField();
    }

    public n7 getSearchListener() {
        return this.E0;
    }

    @Override
    public jra getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override
    public l67 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override
    public final boolean j() {
        gra graVar = this.C0;
        if (graVar.b && !graVar.a.N()) {
            return false;
        }
        return true;
    }

    @Override
    public final void o() {
        this.C0.a.setSearchFieldText("");
    }

    @Override
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.C0.a.setSearchFieldCaption(charSequence);
    }

    @Override
    public void setSearchFieldHint(CharSequence charSequence) {
        this.C0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        gra graVar = this.C0;
        if (graVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            ara araVar = graVar.a;
            if (graVar.isLaidOut() && araVar.O() && (!graVar.b || (araVar.N() && araVar.getActionModeFactor() > 0.0f))) {
                z2 = true;
            }
            Y(z, z2);
            return;
        }
        super.setVisibility(i);
    }

    @Override
    public final boolean v() {
        return this.D0;
    }

    @Override
    public final boolean w() {
        return this.C0.a.N;
    }

    @Override
    public final boolean x() {
        return this.C0.a.N;
    }
}
