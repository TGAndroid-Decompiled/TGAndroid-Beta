package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class nj2 extends hc2 {
    public pdb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override
    public ee2 getItemType() {
        return ee2.K;
    }

    @Override
    public int getLayoutHeight() {
        return getMeasuredHeight();
    }

    @Override
    public float getSlidingOffsetX() {
        return 0.0f;
    }

    @Override
    public final q8 i0(qh7 qh7Var, boolean z) {
        pdb pdbVar = this.H0;
        if (pdbVar == null) {
            pdbVar = new pdb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = pdbVar;
        }
        pdbVar.a(qh7Var, !z);
        return this.H0;
    }

    @Override
    public final void t(qh7 qh7Var, boolean z, boolean z2) {
        pdb pdbVar;
        if (!z && (pdbVar = this.H0) != null) {
            pdbVar.a(null, false);
        }
        super.t(qh7Var, z, z2);
    }
}
