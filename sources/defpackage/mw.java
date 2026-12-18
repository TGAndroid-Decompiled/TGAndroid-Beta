package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class mw extends x98 {
    public final ow c;

    public mw(ow owVar) {
        this.c = owVar;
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
        if (this.c.e.items.contains(((lw) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(z2d z2dVar, int i) {
        ww wwVar;
        ow owVar = this.c;
        dy dyVar = owVar.y;
        o oVar = owVar.H;
        TL_iv.PageBlock pageBlock = owVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            bw bwVar = new bw(owVar.getContext(), oVar, dyVar, 1);
            bwVar.a((TL_iv.pageBlockPhoto) pageBlock, dyVar.I.cached_page, false, true);
            wwVar = bwVar;
        } else {
            ww wwVar2 = new ww(owVar.getContext(), oVar, dyVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wwVar2.b(pageblockvideo, (xw) oVar.H.f(pageblockvideo.video_id), false, true);
            wwVar = wwVar2;
        }
        z2dVar.addView(wwVar);
        ?? obj = new Object();
        obj.b = wwVar;
        obj.a = pageBlock;
        return obj;
    }
}
