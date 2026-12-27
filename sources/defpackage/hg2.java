package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class hg2 extends ac2 {
    @Override
    public final void c0(vh7 vh7Var, boolean z) {
        boolean z2;
        if (!z && (vh7Var == null || vh7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.c0(vh7Var, z2);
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
    public nh7 getCurrentPosition() {
        return null;
    }

    @Override
    public xd2 getItemType() {
        return xd2.J;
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
    public final s71 l0() {
        return new o28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        vh7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.c0(messageObject, true);
        }
    }
}
