package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class kw extends y48 {
    public final mw c;

    public kw(mw mwVar) {
        this.c = mwVar;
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
        if (this.c.e.items.contains(((jw) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(yvc yvcVar, int i) {
        uw uwVar;
        mw mwVar = this.c;
        ay ayVar = mwVar.y;
        o oVar = mwVar.E;
        TL_iv.PageBlock pageBlock = mwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            zv zvVar = new zv(mwVar.getContext(), oVar, ayVar, 1);
            zvVar.a((TL_iv.pageBlockPhoto) pageBlock, ayVar.F.cached_page, false, true);
            uwVar = zvVar;
        } else {
            uw uwVar2 = new uw(mwVar.getContext(), oVar, ayVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uwVar2.b(pageblockvideo, (vw) oVar.E.f(pageblockvideo.video_id), false, true);
            uwVar = uwVar2;
        }
        yvcVar.addView(uwVar);
        ?? obj = new Object();
        obj.b = uwVar;
        obj.a = pageBlock;
        return obj;
    }
}
