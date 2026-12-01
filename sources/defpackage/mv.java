package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class mv extends zy7 {
    public final ov c;

    public mv(ov ovVar) {
        this.c = ovVar;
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
        if (this.c.e.items.contains(((lv) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(enc encVar, int i) {
        wv wvVar;
        ov ovVar = this.c;
        cx cxVar = ovVar.y;
        o oVar = ovVar.E;
        TL_iv.PageBlock pageBlock = ovVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            bv bvVar = new bv(ovVar.getContext(), oVar, cxVar, 1);
            bvVar.a((TL_iv.pageBlockPhoto) pageBlock, cxVar.F.cached_page, false, true);
            wvVar = bvVar;
        } else {
            wv wvVar2 = new wv(ovVar.getContext(), oVar, cxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wvVar2.b(pageblockvideo, (xv) oVar.E.f(pageblockvideo.video_id), false, true);
            wvVar = wvVar2;
        }
        encVar.addView(wvVar);
        ?? obj = new Object();
        obj.b = wvVar;
        obj.a = pageBlock;
        return obj;
    }
}
