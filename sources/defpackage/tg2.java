package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class tg2 extends z92 {
    public e3b H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.K;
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
    public final o8 k0(xa7 xa7Var, boolean z) {
        e3b e3bVar = this.H0;
        if (e3bVar == null) {
            e3bVar = new e3b(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = e3bVar;
        }
        e3bVar.a(xa7Var, !z);
        return this.H0;
    }

    @Override
    public final void u(xa7 xa7Var, boolean z, boolean z2) {
        e3b e3bVar;
        if (!z && (e3bVar = this.H0) != null) {
            e3bVar.a(null, false);
        }
        super.u(xa7Var, z, z2);
    }
}
