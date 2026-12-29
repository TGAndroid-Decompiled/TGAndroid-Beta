package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ug2 extends aa2 {
    public x4b H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override
    public vb2 getItemType() {
        return vb2.K;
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
    public final o8 k0(dc7 dc7Var, boolean z) {
        x4b x4bVar = this.H0;
        if (x4bVar == null) {
            x4bVar = new x4b(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = x4bVar;
        }
        x4bVar.a(dc7Var, !z);
        return this.H0;
    }

    @Override
    public final void u(dc7 dc7Var, boolean z, boolean z2) {
        x4b x4bVar;
        if (!z && (x4bVar = this.H0) != null) {
            x4bVar.a(null, false);
        }
        super.u(dc7Var, z, z2);
    }
}
