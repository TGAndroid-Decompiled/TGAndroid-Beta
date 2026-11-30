package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class rl2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public rl2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((sl2) this.b).p.o0;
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
                sl2 sl2Var = (sl2) obj;
                sl2Var.f = true;
                sl2Var.p.invalidate();
                return;
            default:
                pic picVar = (pic) obj;
                TextureView textureView = picVar.K;
                if (textureView != null && !picVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new epb(this, (byte) 15)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                pic picVar = (pic) this.b;
                rl2 rl2Var = picVar.I;
                if (rl2Var != null) {
                    if (i == 4) {
                        rl2Var.seekTo(0L);
                        picVar.I.play();
                        return;
                    } else if (i == 1) {
                        rl2Var.play();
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
                gl.d3(new ql2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
