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
                mp5 mp5Var = gxVar.a;
                sp6 sp6Var = mp5Var.H;
                long j = pageblockvideo.video_id;
                hx a = hx.a(mp5Var.x, gxVar);
                gxVar.c(a);
                sp6Var.k(j, a);
            }
        }
    }
}
