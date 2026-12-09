package defpackage;

import org.telegram.messenger.video.VideoPlayerHolderBase;
import org.telegram.tgnet.tl.TL_iv;
public final class tw extends VideoPlayerHolderBase {
    public final uw a;

    public tw(uw uwVar) {
        this.a = uwVar;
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
            uw uwVar = this.a;
            uwVar.n.setAlpha(1.0f);
            TL_iv.pageBlockVideo pageblockvideo = uwVar.M;
            if (pageblockvideo != null) {
                ko5 ko5Var = uwVar.a;
                wn6 wn6Var = ko5Var.E;
                long j = pageblockvideo.video_id;
                vw a = vw.a(ko5Var.x, uwVar);
                uwVar.c(a);
                wn6Var.k(j, a);
            }
        }
    }
}
