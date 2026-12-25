package defpackage;

import android.view.TextureView;
public abstract class bv5 extends TextureView {
    @Override
    public void invalidate() {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate();
        }
    }

    @Override
    public final void invalidate(int i, int i2, int i3, int i4) {
        if (zu5.c) {
            zu5.b.add(this);
        } else {
            super.invalidate(i, i2, i3, i4);
        }
    }
}
