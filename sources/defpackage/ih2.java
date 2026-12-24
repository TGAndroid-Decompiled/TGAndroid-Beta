package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ih2 extends ea2 {
    public q6b E0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override
    public ac2 getItemType() {
        return ac2.H;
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
    public final q8 j0(fc7 fc7Var, boolean z) {
        q6b q6bVar = this.E0;
        if (q6bVar == null) {
            q6bVar = new q6b(getCurrentAccount(), getResourcesProvider(), this);
            this.E0 = q6bVar;
        }
        q6bVar.a(fc7Var, !z);
        return this.E0;
    }

    @Override
    public final void u(fc7 fc7Var, boolean z, boolean z2) {
        q6b q6bVar;
        if (!z && (q6bVar = this.E0) != null) {
            q6bVar.a(null, false);
        }
        super.u(fc7Var, z, z2);
    }
}
