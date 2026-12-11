package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class jw extends b28 {
    public final lw c;

    public jw(lw lwVar) {
        this.c = lwVar;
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
        if (this.c.e.items.contains(((iw) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(mqc mqcVar, int i) {
        tw twVar;
        lw lwVar = this.c;
        zx zxVar = lwVar.y;
        o oVar = lwVar.E;
        TL_iv.PageBlock pageBlock = lwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            yv yvVar = new yv(lwVar.getContext(), oVar, zxVar, 1);
            yvVar.a((TL_iv.pageBlockPhoto) pageBlock, zxVar.F.cached_page, false, true);
            twVar = yvVar;
        } else {
            tw twVar2 = new tw(lwVar.getContext(), oVar, zxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            twVar2.b(pageblockvideo, (uw) oVar.E.f(pageblockvideo.video_id), false, true);
            twVar = twVar2;
        }
        mqcVar.addView(twVar);
        ?? obj = new Object();
        obj.b = twVar;
        obj.a = pageBlock;
        return obj;
    }
}
