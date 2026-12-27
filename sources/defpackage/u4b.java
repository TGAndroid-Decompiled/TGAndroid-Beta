package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class u4b extends t7 {
    public final t4b F0;
    public boolean G0;
    public p7 H0;
    public boolean I0;
    public boolean J0;

    public u4b(Context context, t4b t4bVar, int i, int i2, boolean z, krd krdVar) {
        super(context, null, i, i2, z, krdVar);
        this.I0 = true;
        this.J0 = true;
        this.F0 = t4bVar;
        setDelegate(new r4b(t4bVar));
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
        n4b n4bVar = this.F0.a;
        if (n4bVar.Q) {
            n4bVar.y(z);
            return false;
        }
        return n4bVar.V(z, true);
    }

    public final void X() {
        if (!this.I0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.I0;
        t4b t4bVar = this.F0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                t4bVar.f = true;
                t4bVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !t4bVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !t4bVar.a.N()) {
            t4bVar.f = true;
        }
        t4bVar.requestLayout();
    }

    public t4b getParentMenu() {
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
    public w4b getSubMenuOverlay() {
        return this.F0.a.getMenuOverlay();
    }

    @Override
    public qf7 getSubMenuOverlayHost() {
        return this.F0.a;
    }

    @Override
    public final boolean j() {
        t4b t4bVar = this.F0;
        if (t4bVar.b && !t4bVar.a.M()) {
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
        t4b t4bVar = this.F0;
        if (t4bVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            n4b n4bVar = t4bVar.a;
            if (t4bVar.isLaidOut() && n4bVar.N() && (!t4bVar.b || (n4bVar.M() && n4bVar.getActionModeFactor() > 0.0f))) {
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
