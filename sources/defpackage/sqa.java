package defpackage;

import android.content.Context;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class sqa extends r7 {
    public final rqa C0;
    public boolean D0;
    public n7 E0;
    public boolean F0;
    public boolean G0;

    public sqa(Context context, rqa rqaVar, int i, int i2, boolean z, atb atbVar) {
        super(context, null, i, i2, z, atbVar);
        this.F0 = true;
        this.G0 = true;
        this.C0 = rqaVar;
        setDelegate(new pqa(rqaVar));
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
        lqa lqaVar = this.C0.a;
        if (lqaVar.N) {
            lqaVar.x(z);
            return false;
        }
        return lqaVar.V(z, true);
    }

    public final void X() {
        if (!this.F0) {
            super.setVisibility(8);
        }
    }

    public final void Y(boolean z, boolean z2) {
        boolean z3 = this.F0;
        rqa rqaVar = this.C0;
        if (z3 == z) {
            if (!z && !z2 && getVisibility() != 8) {
                super.setVisibility(8);
                rqaVar.f = true;
                rqaVar.requestLayout();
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
            if (!z2 || !isLaidOut() || !rqaVar.isLaidOut()) {
                super.setVisibility(8);
            }
        }
        if (!z2 || !rqaVar.a.O()) {
            rqaVar.f = true;
        }
        rqaVar.requestLayout();
    }

    public rqa getParentMenu() {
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
    public uqa getSubMenuOverlay() {
        return this.C0.a.getMenuOverlay();
    }

    @Override
    public s57 getSubMenuOverlayHost() {
        return this.C0.a;
    }

    @Override
    public final boolean j() {
        rqa rqaVar = this.C0;
        if (rqaVar.b && !rqaVar.a.N()) {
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
        rqa rqaVar = this.C0;
        if (rqaVar != null && i != 4) {
            boolean z2 = false;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            lqa lqaVar = rqaVar.a;
            if (rqaVar.isLaidOut() && lqaVar.O() && (!rqaVar.b || (lqaVar.N() && lqaVar.getActionModeFactor() > 0.0f))) {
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
