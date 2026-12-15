package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ih2 extends fa2 {
    public v4b E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public ta7 getCurrentPosition() {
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
    public final q8 j0(bb7 bb7Var, boolean z) {
        v4b v4bVar = this.E0;
        if (v4bVar == null) {
            v4bVar = new v4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = v4bVar;
        }
        v4bVar.a(bb7Var, !z);
        return this.E0;
    }

    @Override
    public final void w(bb7 bb7Var, boolean z, boolean z2) {
        v4b v4bVar;
        if (!z && (v4bVar = this.E0) != null) {
            v4bVar.a(null, false);
        }
        super.w(bb7Var, z, z2);
    }
}
