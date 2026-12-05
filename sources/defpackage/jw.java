package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class jw extends VideoPlayerHolderBase {
    public final kw a;

    public jw(kw kwVar) {
        this.a = kwVar;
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
            kw kwVar = this.a;
            kwVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = kwVar.M;
            if (pageblockvideo != null) {
                an5 an5Var = kwVar.a;
                lm6 lm6Var = an5Var.E;
                long j = pageblockvideo.video_id;
                lw a = lw.a(an5Var.x, kwVar);
                kwVar.c(a);
                lm6Var.k(j, a);
            }
        }
    }
}
