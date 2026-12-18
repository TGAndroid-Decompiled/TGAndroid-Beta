package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class mf2 extends hb2 {
    @Override
    public final void d0(ug7 ug7Var, boolean z) {
        boolean z2;
        if (!z && (ug7Var == null || ug7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.d0(ug7Var, z2);
    }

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
        return ed2.J;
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
    public final y61 l0() {
        return new f18(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ug7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.d0(messageObject, true);
        }
    }
}
