package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class doa extends r7 {
    public final coa A0;
    public boolean B0;
    public n7 C0;
    public boolean D0;
    public boolean E0;

    public doa(Context context, coa coaVar, int i, int i2, boolean z, kqb kqbVar) {
        super(context, null, i, i2, z, kqbVar);
        this.D0 = true;
        this.E0 = true;
        this.A0 = coaVar;
        setDelegate(new zna(coaVar));
    }

    @Override
    public final void F() {
        n7 n7Var = this.C0;
        if (n7Var != null) {
            n7Var.k(getSearchField());
        }
    }

    @Override
    public final void G(boolean z) {
        this.A0.a.F(z, true);
    }

    @Override
    public final r7 K(n7 n7Var) {
        this.C0 = n7Var;
        return this;
    }

    @Override
    public final r7 M() {
        N();
        return this;
    }

    @Override
    public final r7 N() {
        this.B0 = true;
        this.A0.a.setSearchItem(this);
        return this;
    }

    @Override
    public final void P(CharSequence charSequence, boolean z) {
        this.A0.a.setSearchFieldText(charSequence);
    }

    @Override
    public final boolean T(boolean z) {
        vna vnaVar = this.A0.a;
        if (vnaVar.L) {
            vnaVar.o(z);
            return false;
        }
        return vnaVar.F(z, true);
    }

    public final void X() {
        if (!this.D0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.D0;
        coa coaVar = this.A0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                coaVar.f = true;
                coaVar.requestLayout();
                return;
            } else if (z && getVisibility() != 0) {
                super.setVisibility(0);
                return;
            } else {
                return;
            }
        }
        this.D0 = z;
        if (z) {
            setEnabled(this.E0);
            super.setVisibility(0);
        } else {
            this.E0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !coaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !coaVar.a.A()) {
            coaVar.f = true;
        }
        coaVar.requestLayout();
    }

    public coa getParentMenu() {
        return this.A0;
    }

    @Override
    public EditTextBoldCursor getSearchField() {
        return this.A0.a.getSearchField();
    }

    public n7 getSearchListener() {
        return this.C0;
    }

    @Override
    public foa getSubMenuOverlay() {
        return this.A0.a.getMenuOverlay();
    }

    @Override
    public s37 getSubMenuOverlayHost() {
        return this.A0.a;
    }

    @Override
    public final boolean j() {
        coa coaVar = this.A0;
        if (coaVar.b && !coaVar.a.z()) {
            return false;
        }
        return true;
    }

    @Override
    public final void o() {
        this.A0.a.setSearchFieldText("");
    }

    @Override
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.A0.a.setSearchFieldCaption(charSequence);
    }

    @Override
    public void setSearchFieldHint(CharSequence charSequence) {
        this.A0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        coa coaVar = this.A0;
        if (coaVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            vna vnaVar = coaVar.a;
            if (coaVar.isLaidOut() && vnaVar.A() && (!coaVar.b || (vnaVar.z() && vnaVar.getActionModeFactor() > 0.0f))) {
                z2 = true;
            }
            Y(z, z2);
            return;
        }
        super.setVisibility(i);
    }

    @Override
    public final boolean v() {
        return this.B0;
    }

    @Override
    public final boolean w() {
        return this.A0.a.L;
    }

    @Override
    public final boolean x() {
        return this.A0.a.L;
    }
}
