package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class qc2 extends s82 {
    @Override
    public final void c0(z77 z77Var, boolean z) {
        boolean z2;
        if (!z && (z77Var == null || z77Var.D != 21)) {
            z2 = false;
        } else {
            z2 = true;
        }
        super.c0(z77Var, z2);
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
    public r77 getCurrentPosition() {
        return null;
    }

    @Override
    public na2 getItemType() {
        return na2.J;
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
    public final d61 k0() {
        return new hs7(this, getCurrentAccount(), getResourcesProvider());
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        z77 messageObject = getMessageObject();
        if (messageObject != null && messageObject.D == 21) {
            super.c0(messageObject, true);
        }
    }
}
