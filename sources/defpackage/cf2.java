package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class cf2 extends ea2 {
    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public sa7 getCurrentPosition() {
        return null;
    }

    @Override
    public bc2 getItemType() {
        return bc2.F;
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
    public TextPaint getTextLayoutPaint() {
        int i;
        ab7 messageObject = getMessageObject();
        if (this.f0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) U("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final h61 l0() {
        return new nz7(this, getCurrentAccount(), getResourcesProvider());
    }
}
