package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class og2 extends gc2 {
    @Override
    public final void c0(qh7 qh7Var, boolean z) {
        boolean z2;
        if (!z && (qh7Var == null || qh7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.c0(qh7Var, z2);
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
    public ih7 getCurrentPosition() {
        return null;
    }

    @Override
    public ee2 getItemType() {
        return ee2.J;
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
    public final w71 k0() {
        return new g28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        qh7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.c0(messageObject, true);
        }
    }
}
