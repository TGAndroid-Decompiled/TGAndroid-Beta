package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ih2 extends fa2 {
    public x4b E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public va7 getCurrentPosition() {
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
    public final q8 j0(db7 db7Var, boolean z) {
        x4b x4bVar = this.E0;
        if (x4bVar == null) {
            x4bVar = new x4b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = x4bVar;
        }
        x4bVar.a(db7Var, !z);
        return this.E0;
    }

    @Override
    public final void w(db7 db7Var, boolean z, boolean z2) {
        x4b x4bVar;
        if (!z && (x4bVar = this.E0) != null) {
            x4bVar.a(null, false);
        }
        super.w(db7Var, z, z2);
    }
}
