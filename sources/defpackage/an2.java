package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class an2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public an2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((bn2) this.b).p.o0;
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
                bn2 bn2Var = (bn2) obj;
                bn2Var.f = true;
                bn2Var.p.invalidate();
                return;
            default:
                amc amcVar = (amc) obj;
                TextureView textureView = amcVar.K;
                if (textureView != null && !amcVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new kfb(this, (byte) 17)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                amc amcVar = (amc) this.b;
                an2 an2Var = amcVar.I;
                if (an2Var != null) {
                    if (i == 4) {
                        an2Var.seekTo(0L);
                        amcVar.I.play();
                        return;
                    } else if (i == 1) {
                        an2Var.play();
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
                pl.e3(new zm2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
