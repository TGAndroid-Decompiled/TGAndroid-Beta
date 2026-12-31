package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class hf2 extends t82 {
    public bya H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public r77 getCurrentPosition() {
        return null;
    }

    @Override
    public na2 getItemType() {
        return na2.K;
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
    public final q8 i0(z77 z77Var, boolean z) {
        bya byaVar = this.H0;
        if (byaVar == null) {
            byaVar = new bya(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = byaVar;
        }
        byaVar.a(z77Var, !z);
        return this.H0;
    }

    @Override
    public final void t(z77 z77Var, boolean z, boolean z2) {
        bya byaVar;
        if (!z && (byaVar = this.H0) != null) {
            byaVar.a(null, false);
        }
        super.t(z77Var, z, z2);
    }
}
