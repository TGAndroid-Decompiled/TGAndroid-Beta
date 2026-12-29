package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class ae2 extends z92 {
    @Override
    public final void e0(dc7 dc7Var, boolean z) {
        boolean z2;
        if (!z && (dc7Var == null || dc7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.e0(dc7Var, z2);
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
    public ub7 getCurrentPosition() {
        return null;
    }

    @Override
    public vb2 getItemType() {
        return vb2.J;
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
    public final p61 m0() {
        return new pw7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dc7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.e0(messageObject, true);
        }
    }
}
