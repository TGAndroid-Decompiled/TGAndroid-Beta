package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class kx extends ib8 {
    public final mx c;

    public kx(mx mxVar) {
        this.c = mxVar;
    }

    @Override
    public final int b() {
        TL_iv.pageBlockSlideshow pageblockslideshow = this.c.e;
        if (pageblockslideshow == null) {
            return 0;
        }
        return pageblockslideshow.items.size();
    }

    @Override
    public final int c(Object obj) {
        if (this.c.e.items.contains(((jx) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(poe poeVar, int i) {
        ux uxVar;
        mx mxVar = this.c;
        bz bzVar = mxVar.y;
        o oVar = mxVar.H;
        TL_iv.PageBlock pageBlock = mxVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            zw zwVar = new zw(mxVar.getContext(), oVar, bzVar, 1);
            zwVar.a((TL_iv.pageBlockPhoto) pageBlock, bzVar.I.cached_page, false, true);
            uxVar = zwVar;
        } else {
            ux uxVar2 = new ux(mxVar.getContext(), oVar, bzVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uxVar2.b(pageblockvideo, (vx) oVar.H.f(pageblockvideo.video_id), false, true);
            uxVar = uxVar2;
        }
        poeVar.addView(uxVar);
        ?? obj = new Object();
        obj.b = uxVar;
        obj.a = pageBlock;
        return obj;
    }
}
