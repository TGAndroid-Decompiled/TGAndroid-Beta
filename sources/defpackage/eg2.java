package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class eg2 extends hb2 {
    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public mg7 getCurrentPosition() {
        return null;
    }

    @Override
    public ed2 getItemType() {
        return ed2.I;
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
        ug7 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) T("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final y61 l0() {
        return new r58(this, getCurrentAccount(), getResourcesProvider());
    }
}
