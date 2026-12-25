package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class gh2 extends gc2 {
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
        return ee2.I;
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
        qh7 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) Q("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final w71 k0() {
        return new s68(this, getCurrentAccount(), getResourcesProvider());
    }
}
