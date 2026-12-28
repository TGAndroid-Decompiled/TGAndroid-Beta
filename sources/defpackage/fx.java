package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class fx extends VideoPlayerHolderBase {
    public final gx a;

    public fx(gx gxVar) {
        this.a = gxVar;
    }

    @Override
    public final boolean needRepeat() {
        return true;
    }

    @Override
    public final void onRenderedFirstFrame() {
        super.onRenderedFirstFrame();
        if (!this.firstFrameRendered) {
            this.firstFrameRendered = true;
            gx gxVar = this.a;
            gxVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = gxVar.P;
            if (pageblockvideo != null) {
                kp5 kp5Var = gxVar.a;
                xo6 xo6Var = kp5Var.H;
                long j = pageblockvideo.video_id;
                hx a = hx.a(kp5Var.x, gxVar);
                gxVar.c(a);
                xo6Var.k(j, a);
            }
        }
    }
}
