package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class gj2 extends bc2 {
    public ieb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override
    public xd2 getItemType() {
        return xd2.K;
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
    public final q8 j0(vh7 vh7Var, boolean z) {
        ieb iebVar = this.H0;
        if (iebVar == null) {
            iebVar = new ieb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = iebVar;
        }
        iebVar.a(vh7Var, !z);
        return this.H0;
    }

    @Override
    public final void r(vh7 vh7Var, boolean z, boolean z2) {
        ieb iebVar;
        if (!z && (iebVar = this.H0) != null) {
            iebVar.a(null, false);
        }
        super.r(vh7Var, z, z2);
    }
}
