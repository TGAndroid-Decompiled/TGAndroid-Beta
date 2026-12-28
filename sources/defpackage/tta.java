package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class tta extends r7 {
    public final sta F0;
    public boolean G0;
    public n7 H0;
    public boolean I0;
    public boolean J0;

    public tta(Context context, sta staVar, int i, int i2, boolean z, wie wieVar) {
        super(context, null, i, i2, z, wieVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = staVar;
        setDelegate(new qta(staVar));
    }

    @Override
    public final void F() {
        n7 n7Var = this.H0;
        if (n7Var != null) {
            n7Var.k(getSearchField());
        }
    }

    @Override
    public final void G(boolean z) {
        this.F0.a.V(z, true);
    }

    @Override
    public final r7 K(n7 n7Var) {
        this.H0 = n7Var;
        return this;
    }

    @Override
    public final r7 M() {
        N();
        return this;
    }

    @Override
    public final r7 N() {
        this.G0 = true;
        this.F0.a.setSearchItem(this);
        return this;
    }

    @Override
    public final void P(CharSequence charSequence, boolean z) {
        this.F0.a.setSearchFieldText(charSequence);
    }

    @Override
    public final boolean T(boolean z) {
        mta mtaVar = this.F0.a;
        if (mtaVar.Q) {
            mtaVar.y(z);
            return false;
        }
        return mtaVar.V(z, true);
    }

    public final void X() {
        if (!this.I0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.I0;
        sta staVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                staVar.f = true;
                staVar.requestLayout();
                return;
            } else if (z && getVisibility() != 0) {
                super.setVisibility(0);
                return;
            } else {
                return;
            }
        }
        this.I0 = z;
        if (z) {
            setEnabled(this.J0);
            super.setVisibility(0);
        } else {
            this.J0 = isEnabled();
            setEnabled(false);
            if (!z2 || !isLaidOut() || !staVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !staVar.a.O()) {
            staVar.f = true;
        }
        staVar.requestLayout();
    }

    public sta getParentMenu() {
        return this.F0;
    }

    @Override
    public EditTextBoldCursor getSearchField() {
        return this.F0.a.getSearchField();
    }

    public n7 getSearchListener() {
        return this.H0;
    }

    @Override
    public vta getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override
    public s87 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override
    public final boolean j() {
        sta staVar = this.F0;
        if (staVar.b && !staVar.a.N()) {
            return false;
        }
        return true;
    }

    @Override
    public final void o() {
        this.F0.a.setSearchFieldText("");
    }

    @Override
    public void setSearchFieldCaption(CharSequence charSequence) {
        this.F0.a.setSearchFieldCaption(charSequence);
    }

    @Override
    public void setSearchFieldHint(CharSequence charSequence) {
        this.F0.a.setSearchFieldHint(charSequence);
        setContentDescription(charSequence);
    }

    @Override
    public void setVisibility(int i) {
        boolean z;
        sta staVar = this.F0;
        if (staVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            mta mtaVar = staVar.a;
            if (staVar.isLaidOut() && mtaVar.O() && (!staVar.b || (mtaVar.N() && mtaVar.getActionModeFactor() > 0.0f))) {
                z2 = true;
            }
            Y(z, z2);
            return;
        }
        super.setVisibility(i);
    }

    @Override
    public final boolean v() {
        return this.G0;
    }

    @Override
    public final boolean w() {
        return this.F0.a.Q;
    }

    @Override
    public final boolean x() {
        return this.F0.a.Q;
    }
}
