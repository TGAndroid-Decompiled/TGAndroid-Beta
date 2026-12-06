package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class fw extends h18 {
    public final hw c;

    public fw(hw hwVar) {
        this.c = hwVar;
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
        if (this.c.e.items.contains(((ew) obj).a)) {
            return -1;
        }
        return -2;
    }

    @Override
    public final Object e(cqc cqcVar, int i) {
        pw pwVar;
        hw hwVar = this.c;
        vx vxVar = hwVar.y;
        o oVar = hwVar.E;
        TL_iv.PageBlock pageBlock = hwVar.e.items.get(i);
        if (pageBlock instanceof TL_iv.pageBlockPhoto) {
            uv uvVar = new uv(hwVar.getContext(), oVar, vxVar, 1);
            uvVar.a((TL_iv.pageBlockPhoto) pageBlock, vxVar.F.cached_page, false, true);
            pwVar = uvVar;
        } else {
            pw pwVar2 = new pw(hwVar.getContext(), oVar, vxVar, 1);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            pwVar2.b(pageblockvideo, (qw) oVar.E.f(pageblockvideo.video_id), false, true);
            pwVar = pwVar2;
        }
        cqcVar.addView(pwVar);
        ?? obj = new Object();
        obj.b = pwVar;
        obj.a = pageBlock;
        return obj;
    }
}
