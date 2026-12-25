package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c4b extends t7 {
    public final b4b F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public c4b(Context context, b4b b4bVar, int i, int i2, boolean z, z6c z6cVar) {
        super(context, null, i, i2, z, z6cVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = b4bVar;
        setDelegate(new z3b(b4bVar));
    }

    @Override
    public final void F() {
        p7 p7Var = this.H0;
        if (p7Var != null) {
            p7Var.k(getSearchField());
        }
    }

    @Override
    public final void G(boolean z) {
        this.F0.a.V(z, true);
    }

    @Override
    public final t7 K(p7 p7Var) {
        this.H0 = p7Var;
        return this;
    }

    @Override
    public final t7 M() {
        N();
        return this;
    }

    @Override
    public final t7 N() {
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
        v3b v3bVar = this.F0.a;
        if (v3bVar.Q) {
            v3bVar.z(z);
            return false;
        }
        return v3bVar.V(z, true);
    }

    public final void X() {
        if (!this.I0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.I0;
        b4b b4bVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                b4bVar.f = true;
                b4bVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !b4bVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !b4bVar.a.O()) {
            b4bVar.f = true;
        }
        b4bVar.requestLayout();
    }

    public b4b getParentMenu() {
        return this.F0;
    }

    @Override
    public EditTextBoldCursor getSearchField() {
        return this.F0.a.getSearchField();
    }

    public p7 getSearchListener() {
        return this.H0;
    }

    @Override
    public e4b getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override
    public kf7 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override
    public final boolean j() {
        b4b b4bVar = this.F0;
        if (b4bVar.b && !b4bVar.a.N()) {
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
        b4b b4bVar = this.F0;
        if (b4bVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            v3b v3bVar = b4bVar.a;
            if (b4bVar.isLaidOut() && v3bVar.O() && (!b4bVar.b || (v3bVar.N() && v3bVar.getActionModeFactor() > 0.0f))) {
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
