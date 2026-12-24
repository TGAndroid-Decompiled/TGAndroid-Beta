package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class sn2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public sn2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((tn2) this.b).p.o0;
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
                tn2 tn2Var = (tn2) obj;
                tn2Var.f = true;
                tn2Var.p.invalidate();
                return;
            default:
                ttc ttcVar = (ttc) obj;
                TextureView textureView = ttcVar.O;
                if (textureView != null && !ttcVar.K) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new eeb(this, (byte) 24)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                ttc ttcVar = (ttc) this.b;
                sn2 sn2Var = ttcVar.M;
                if (sn2Var != null) {
                    if (i == 4) {
                        sn2Var.seekTo(0L);
                        ttcVar.M.play();
                        return;
                    } else if (i == 1) {
                        sn2Var.play();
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
                bm.g3(new rn2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
