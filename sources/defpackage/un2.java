package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class un2 extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public un2(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return !((vn2) this.b).p.o0;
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
                vn2 vn2Var = (vn2) obj;
                vn2Var.f = true;
                vn2Var.p.invalidate();
                return;
            default:
                aqc aqcVar = (aqc) obj;
                TextureView textureView = aqcVar.K;
                if (textureView != null && !aqcVar.G) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new ecb(this, (byte) 24)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 1:
                aqc aqcVar = (aqc) this.b;
                un2 un2Var = aqcVar.I;
                if (un2Var != null) {
                    if (i == 4) {
                        un2Var.seekTo(0L);
                        aqcVar.I.play();
                        return;
                    } else if (i == 1) {
                        un2Var.play();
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
                bm.f3(new tn2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
