package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class li2 extends ib2 {
    public rcb H0;

    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override
    public ed2 getItemType() {
        return ed2.K;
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
    public final q8 j0(ug7 ug7Var, boolean z) {
        rcb rcbVar = this.H0;
        if (rcbVar == null) {
            rcbVar = new rcb(getCurrentAccount(), getResourcesProvider(), this);
            this.H0 = rcbVar;
        }
        rcbVar.a(ug7Var, !z);
        return this.H0;
    }

    @Override
    public final void v(ug7 ug7Var, boolean z, boolean z2) {
        rcb rcbVar;
        if (!z && (rcbVar = this.H0) != null) {
            rcbVar.a(null, false);
        }
        super.v(ug7Var, z, z2);
    }
}
