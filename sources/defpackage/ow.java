package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class ow extends VideoPlayerHolderBase {
    public final pw a;

    public ow(pw pwVar) {
        this.a = pwVar;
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
            pw pwVar = this.a;
            pwVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = pwVar.M;
            if (pageblockvideo != null) {
                gn5 gn5Var = pwVar.a;
                qm6 qm6Var = gn5Var.E;
                long j = pageblockvideo.video_id;
                qw a = qw.a(gn5Var.x, pwVar);
                pwVar.c(a);
                qm6Var.k(j, a);
            }
        }
    }
}
