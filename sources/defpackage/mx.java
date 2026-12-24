package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class mx extends mb8 {
    public final ox c;

    public mx(ox oxVar) {
        this.c = oxVar;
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
        if (this.c.e.items.contains(((lx) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(j5d j5dVar, int i) {
        wx wxVar;
        ox oxVar = this.c;
        dz dzVar = oxVar.y;
        o oVar = oxVar.H;
        TL_iv.PageBlock pageBlock = oxVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            bx bxVar = new bx(oxVar.getContext(), oVar, dzVar, 1);
            bxVar.a((TL_iv.pageBlockPhoto) pageBlock, dzVar.I.cached_page, false, true);
            wxVar = bxVar;
        } else {
            wx wxVar2 = new wx(oxVar.getContext(), oVar, dzVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wxVar2.b(pageblockvideo, (xx) oVar.H.f(pageblockvideo.video_id), false, true);
            wxVar = wxVar2;
        }
        j5dVar.addView(wxVar);
        ?? obj = new Object();
        obj.b = wxVar;
        obj.a = pageBlock;
        return obj;
    }
}
