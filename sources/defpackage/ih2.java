package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ih2 extends fa2 {
    public r4b E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public pa7 getCurrentPosition() {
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
    public final q8 j0(xa7 xa7Var, boolean z) {
        r4b r4bVar = this.E0;
        if (r4bVar == null) {
            r4bVar = new r4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = r4bVar;
        }
        r4bVar.a(xa7Var, !z);
        return this.E0;
    }

    @Override
    public final void v(xa7 xa7Var, boolean z, boolean z2) {
        r4b r4bVar;
        if (!z && (r4bVar = this.E0) != null) {
            r4bVar.a(null, false);
        }
        super.v(xa7Var, z, z2);
    }
}
