package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class sl2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public sl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((tl2) this.b).p.o0;
            default:
                return super.needRepeat();
        }
    }

    @Override
    public final void onRenderedFirstFrame() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                tl2 tl2Var = (tl2) obj;
                tl2Var.f = true;
                tl2Var.p.invalidate();
                return;
            default:
                xjc xjcVar = (xjc) obj;
                TextureView textureView = xjcVar.K;
                if (textureView != null && !xjcVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new mqb(this, (byte) 15)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                xjc xjcVar = (xjc) this.b;
                sl2 sl2Var = xjcVar.I;
                if (sl2Var != null) {
                    if (i == 4) {
                        sl2Var.seekTo(0L);
                        xjcVar.I.play();
                        return;
                    } else if (i == 1) {
                        sl2Var.play();
                        return;
                    } else {
                        return;
                    }
                }
                return;
            default:
                super.onStateChanged(z, i);
                return;
        }
    }

    @Override
    public final void onVideoSizeChanged(int i, int i2, int i3, float f) {
        switch (this.a) {
            case 0:
                hl.d3(new rl2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
