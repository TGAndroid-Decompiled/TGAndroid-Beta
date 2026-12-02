package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class iw extends VideoPlayerHolderBase {
    public final jw a;

    public iw(jw jwVar) {
        this.a = jwVar;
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
            jw jwVar = this.a;
            jwVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = jwVar.M;
            if (pageblockvideo != null) {
                sm5 sm5Var = jwVar.a;
                am6 am6Var = sm5Var.E;
                long j = pageblockvideo.video_id;
                kw a = kw.a(sm5Var.x, jwVar);
                jwVar.c(a);
                am6Var.k(j, a);
            }
        }
    }
}
