package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class je2 extends da2 {
    @Override
    public final void d0(fc7 fc7Var, boolean z) {
        boolean z2;
        if (!z && (fc7Var == null || fc7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.d0(fc7Var, z2);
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
    public xb7 getCurrentPosition() {
        return null;
    }

    @Override
    public ac2 getItemType() {
        return ac2.G;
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
    public final e61 l0() {
        return new iw7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fc7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.d0(messageObject, true);
        }
    }
}
