package defpackage;

import android.view.TextureView;
public abstract class rp5 extends TextureView {
    @Override
    public void invalidate() {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (pp5.c) {
            pp5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
