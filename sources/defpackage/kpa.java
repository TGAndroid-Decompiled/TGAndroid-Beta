package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class kpa extends r7 {
    public final jpa A0;
    public boolean B0;
    public n7 C0;
    public boolean D0;
    public boolean E0;

    public kpa(Context context, jpa jpaVar, int i, int i2, boolean z, trb trbVar) {
        super(context, null, i, i2, z, trbVar);
        this.D0 = true;
        this.E0 = true;
        this.A0 = jpaVar;
        setDelegate(new gpa(jpaVar));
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
        cpa cpaVar = this.A0.a;
        if (cpaVar.L) {
            cpaVar.o(z);
            return false;
        }
        return cpaVar.F(z, true);
    }

    public final void X() {
        if (!this.D0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.D0;
        jpa jpaVar = this.A0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                jpaVar.f = true;
                jpaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !jpaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !jpaVar.a.z()) {
            jpaVar.f = true;
        }
        jpaVar.requestLayout();
    }

    public jpa getParentMenu() {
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
    public mpa getSubMenuOverlay() {
        return this.A0.a.getMenuOverlay();
    }

    @Override
    public u47 getSubMenuOverlayHost() {
        return this.A0.a;
    }

    @Override
    public final boolean j() {
        jpa jpaVar = this.A0;
        if (jpaVar.b && !jpaVar.a.y()) {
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
        jpa jpaVar = this.A0;
        if (jpaVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            cpa cpaVar = jpaVar.a;
            if (jpaVar.isLaidOut() && cpaVar.z() && (!jpaVar.b || (cpaVar.y() && cpaVar.getActionModeFactor() > 0.0f))) {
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
