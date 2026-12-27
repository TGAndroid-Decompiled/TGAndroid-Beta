package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class tx extends VideoPlayerHolderBase {
    public final ux a;

    public tx(ux uxVar) {
        this.a = uxVar;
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
            ux uxVar = this.a;
            uxVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = uxVar.P;
            if (pageblockvideo != null) {
                zu5 zu5Var = uxVar.a;
                fv6 fv6Var = zu5Var.H;
                long j = pageblockvideo.video_id;
                vx a = vx.a(zu5Var.x, uxVar);
                uxVar.c(a);
                fv6Var.k(j, a);
            }
        }
    }
}
