package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class sw extends VideoPlayerHolderBase {
    public final tw a;

    public sw(tw twVar) {
        this.a = twVar;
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
            tw twVar = this.a;
            twVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = twVar.M;
            if (pageblockvideo != null) {
                jo5 jo5Var = twVar.a;
                vn6 vn6Var = jo5Var.E;
                long j = pageblockvideo.video_id;
                uw a = uw.a(jo5Var.x, twVar);
                twVar.c(a);
                vn6Var.k(j, a);
            }
        }
    }
}
