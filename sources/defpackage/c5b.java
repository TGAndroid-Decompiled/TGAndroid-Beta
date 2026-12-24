package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class c5b extends t7 {
    public final b5b F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public c5b(Context context, b5b b5bVar, int i, int i2, boolean z, h8c h8cVar) {
        super(context, null, i, i2, z, h8cVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = b5bVar;
        setDelegate(new z4b(b5bVar));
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
        this.F0.a.U(z, true);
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
        v4b v4bVar = this.F0.a;
        if (v4bVar.Q) {
            v4bVar.y(z);
            return false;
        }
        return v4bVar.U(z, true);
    }

    public final void X() {
        if (!this.I0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.I0;
        b5b b5bVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                b5bVar.f = true;
                b5bVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !b5bVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !b5bVar.a.N()) {
            b5bVar.f = true;
        }
        b5bVar.requestLayout();
    }

    public b5b getParentMenu() {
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
    public e5b getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override
    public zf7 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override
    public final boolean j() {
        b5b b5bVar = this.F0;
        if (b5bVar.b && !b5bVar.a.M()) {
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
        b5b b5bVar = this.F0;
        if (b5bVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            v4b v4bVar = b5bVar.a;
            if (b5bVar.isLaidOut() && v4bVar.N() && (!b5bVar.b || (v4bVar.M() && v4bVar.getActionModeFactor() > 0.0f))) {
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
