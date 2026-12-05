package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class aw extends a18 {
    public final cw c;

    public aw(cw cwVar) {
        this.c = cwVar;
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
        if (this.c.e.items.contains(((zv) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(vpc vpcVar, int i) {
        kw kwVar;
        cw cwVar = this.c;
        qx qxVar = cwVar.y;
        o oVar = cwVar.E;
        TL_iv.PageBlock pageBlock = cwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            pv pvVar = new pv(cwVar.getContext(), oVar, qxVar, 1);
            pvVar.a((TL_iv.pageBlockPhoto) pageBlock, qxVar.F.cached_page, false, true);
            kwVar = pvVar;
        } else {
            kw kwVar2 = new kw(cwVar.getContext(), oVar, qxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            kwVar2.b(pageblockvideo, (lw) oVar.E.f(pageblockvideo.video_id), false, true);
            kwVar = kwVar2;
        }
        vpcVar.addView(kwVar);
        ?? obj = new Object();
        obj.b = kwVar;
        obj.a = pageBlock;
        return obj;
    }
}
