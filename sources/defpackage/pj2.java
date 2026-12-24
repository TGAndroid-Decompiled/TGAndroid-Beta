package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class pj2 extends jc2 {
    public oeb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override
    public fe2 getItemType() {
        return fe2.K;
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
    public final q8 i0(fi7 fi7Var, boolean z) {
        oeb oebVar = this.H0;
        if (oebVar == null) {
            oebVar = new oeb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = oebVar;
        }
        oebVar.a(fi7Var, !z);
        return this.H0;
    }

    @Override
    public final void t(fi7 fi7Var, boolean z, boolean z2) {
        oeb oebVar;
        if (!z && (oebVar = this.H0) != null) {
            oebVar.a(null, false);
        }
        super.t(fi7Var, z, z2);
    }
}
