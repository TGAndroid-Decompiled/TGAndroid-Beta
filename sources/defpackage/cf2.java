package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class cf2 extends da2 {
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
        return ac2.F;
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
        fc7 messageObject = getMessageObject();
        if (this.f0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) T("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final e61 l0() {
        return new u08(this, getCurrentAccount(), getResourcesProvider());
    }
}
