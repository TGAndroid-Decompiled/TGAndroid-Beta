package defpackage;

import org.telegram.messenger.ImageReceiver;
public final class pb2 extends z92 {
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
        return vb2.H;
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
    public final p61 m0() {
        return new j15(this, getCurrentAccount(), getResourcesProvider());
    }
}
