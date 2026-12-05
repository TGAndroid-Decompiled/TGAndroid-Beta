package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class usa extends s7 {
    public final tsa C0;
    public boolean D0;
    public o7 E0;
    public boolean F0;
    public boolean G0;

    public usa(Context context, tsa tsaVar, int i, int i2, boolean z, hvb hvbVar) {
        super(context, null, i, i2, z, hvbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = tsaVar;
        setDelegate(new rsa(tsaVar));
    }

    @Override
    public final void F() {
        o7 o7Var = this.E0;
        if (o7Var != null) {
            o7Var.k(getSearchField());
        }
    }

    @Override
    public final void G(boolean z) {
        this.C0.a.U(z, true);
    }

    @Override
    public final s7 K(o7 o7Var) {
        this.E0 = o7Var;
        return this;
    }

    @Override
    public final s7 M() {
        N();
        return this;
    }

    @Override
    public final s7 N() {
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
        nsa nsaVar = this.C0.a;
        if (nsaVar.N) {
            nsaVar.w(z);
            return false;
        }
        return nsaVar.U(z, true);
    }

    public final void X() {
        if (!this.F0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.F0;
        tsa tsaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                tsaVar.f = true;
                tsaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !tsaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !tsaVar.a.N()) {
            tsaVar.f = true;
        }
        tsaVar.requestLayout();
    }

    public tsa getParentMenu() {
        return this.C0;
    }

    @Override
    public EditTextBoldCursor getSearchField() {
        return this.C0.a.getSearchField();
    }

    public o7 getSearchListener() {
        return this.E0;
    }

    @Override
    public wsa getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override
    public x67 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override
    public final boolean j() {
        tsa tsaVar = this.C0;
        if (tsaVar.b && !tsaVar.a.M()) {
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
        tsa tsaVar = this.C0;
        if (tsaVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            nsa nsaVar = tsaVar.a;
            if (tsaVar.isLaidOut() && nsaVar.N() && (!tsaVar.b || (nsaVar.M() && nsaVar.getActionModeFactor() > 0.0f))) {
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
