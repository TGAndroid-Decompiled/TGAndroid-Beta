package defpackage;

import android.text.TextPaint;
import org.telegram.messenger.ImageReceiver;
public final class re2 extends z92 {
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
        return vb2.I;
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
        dc7 messageObject = getMessageObject();
        if (this.i0 && messageObject != null && ((i = messageObject.D) == 34 || i == 35)) {
            return (TextPaint) S("paintChatActionText3");
        }
        return super.getTextLayoutPaint();
    }

    @Override
    public final p61 m0() {
        return new a18(this, getCurrentAccount(), getResourcesProvider());
    }
}
