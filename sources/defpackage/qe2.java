package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class qe2 extends y92 {
    @Override
    public ImageReceiver getAvatarImage() {
        return null;
    }

    @Override
    public float getCheckBoxTranslation() {
        return 0.0f;
    }

    @Override
    public oa7 getCurrentPosition() {
        return null;
    }

    @Override
    public ub2 getItemType() {
        return ub2.I;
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
        xa7 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) S("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final o61 m0() {
        return new uz7(this, getCurrentAccount(), getResourcesProvider());
    }
}
