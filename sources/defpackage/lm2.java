package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class lm2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public lm2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((mm2) this.b).p.o0;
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
                mm2 mm2Var = (mm2) obj;
                mm2Var.f = true;
                mm2Var.p.invalidate();
                return;
            default:
                flc flcVar = (flc) obj;
                TextureView textureView = flcVar.K;
                if (textureView != null && !flcVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new reb(this, (byte) 17)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                flc flcVar = (flc) this.b;
                lm2 lm2Var = flcVar.I;
                if (lm2Var != null) {
                    if (i == 4) {
                        lm2Var.seekTo(0L);
                        flcVar.I.play();
                        return;
                    } else if (i == 1) {
                        lm2Var.play();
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
                gl.d3(new km2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
