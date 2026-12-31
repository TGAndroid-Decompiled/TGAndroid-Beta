package defpackage;

import android.view.TextureView;
import org.telegram.messenger.video.VideoPlayerHolderBase;
public final class bx extends VideoPlayerHolderBase {
    public final byte a;
    public final Object b;

    public bx(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override
    public final boolean needRepeat() {
        switch (this.a) {
            case 0:
                return true;
            case 1:
                return !((ql2) this.b).p.r0;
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
                cx cxVar = (cx) obj;
                super.onRenderedFirstFrame();
                if (!this.firstFrameRendered) {
                    this.firstFrameRendered = true;
                    cxVar.n.setAlpha(1.0f);
                    wlc wlcVar = cxVar.P;
                    if (wlcVar != null) {
                        gm5 gm5Var = cxVar.a;
                        bm6 bm6Var = gm5Var.H;
                        long j = wlcVar.video_id;
                        dx a = dx.a(gm5Var.x, cxVar);
                        cxVar.c(a);
                        bm6Var.k(j, a);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ql2 ql2Var = (ql2) obj;
                ql2Var.f = true;
                ql2Var.p.invalidate();
                return;
            default:
                sof sofVar = (sof) obj;
                TextureView textureView = sofVar.R;
                if (textureView != null && !sofVar.N) {
                    textureView.setAlpha(0.0f);
                    textureView.animate().alpha(1.0f).setListener(new msa(this, (byte) 28)).setDuration(200L);
                    return;
                }
                return;
        }
    }

    @Override
    public final void onStateChanged(boolean z, int i) {
        switch (this.a) {
            case 2:
                sof sofVar = (sof) this.b;
                bx bxVar = sofVar.P;
                if (bxVar != null) {
                    if (i == 4) {
                        bxVar.seekTo(0L);
                        sofVar.P.play();
                        return;
                    } else if (i == 1) {
                        bxVar.play();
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
            case 1:
                pm.h3(new pl2(this, i, i2, i3, (byte) 0));
                return;
            default:
                super.onVideoSizeChanged(i, i2, i3, f);
                return;
        }
    }
}
