package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class hd2 extends s82 {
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
        return na2.I;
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
        z77 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) P("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final d61 k0() {
        return new tw7(this, getCurrentAccount(), getResourcesProvider());
    }
}
