package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class qg2 extends ic2 {
    @Override
    public final void c0(fi7 fi7Var, boolean z) {
        boolean z2;
        if (!z && (fi7Var == null || fi7Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.c0(fi7Var, z2);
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
    public xh7 getCurrentPosition() {
        return null;
    }

    @Override
    public fe2 getItemType() {
        return fe2.J;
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
    public final y71 k0() {
        return new t28(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        fi7 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.c0(messageObject, true);
        }
    }
}
