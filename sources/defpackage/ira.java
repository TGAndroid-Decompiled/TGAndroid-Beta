package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class ira extends r7 {
    public final hra C0;
    public boolean D0;
    public n7 E0;
    public boolean F0;
    public boolean G0;

    public ira(Context context, hra hraVar, int i, int i2, boolean z, stb stbVar) {
        super(context, null, i, i2, z, stbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = hraVar;
        setDelegate(new fra(hraVar));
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
        this.C0.a.U(z, true);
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
        bra braVar = this.C0.a;
        if (braVar.N) {
            braVar.w(z);
            return false;
        }
        return braVar.U(z, true);
    }

    public final void X() {
        if (!this.F0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.F0;
        hra hraVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                hraVar.f = true;
                hraVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !hraVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !hraVar.a.N()) {
            hraVar.f = true;
        }
        hraVar.requestLayout();
    }

    public hra getParentMenu() {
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
    public kra getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override
    public n67 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override
    public final boolean j() {
        hra hraVar = this.C0;
        if (hraVar.b && !hraVar.a.M()) {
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
        hra hraVar = this.C0;
        if (hraVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            bra braVar = hraVar.a;
            if (hraVar.isLaidOut() && braVar.N() && (!hraVar.b || (braVar.M() && braVar.getActionModeFactor() > 0.0f))) {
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
