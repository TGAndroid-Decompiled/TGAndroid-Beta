package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ih2 extends fa2 {
    public u4b E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public sa7 getCurrentPosition() {
        return null;
    }

    @Override
    public bc2 getItemType() {
        return bc2.H;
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
    public final q8 j0(ab7 ab7Var, boolean z) {
        u4b u4bVar = this.E0;
        if (u4bVar == null) {
            u4bVar = new u4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = u4bVar;
        }
        u4bVar.a(ab7Var, !z);
        return this.E0;
    }

    @Override
    public final void w(ab7 ab7Var, boolean z, boolean z2) {
        u4b u4bVar;
        if (!z && (u4bVar = this.E0) != null) {
            u4bVar.a(null, false);
        }
        super.w(ab7Var, z, z2);
    }
}
