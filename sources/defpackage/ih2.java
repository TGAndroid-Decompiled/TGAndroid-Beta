package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class ih2 extends ic2 {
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
        return fe2.I;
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
        fi7 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) Q("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final y71 k0() {
        return new g78(this, getCurrentAccount(), getResourcesProvider());
    }
}
