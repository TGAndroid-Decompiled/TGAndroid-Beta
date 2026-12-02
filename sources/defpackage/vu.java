package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class vu extends sc9 {
    public final yu c;

    public vu(yu yuVar) {
        this.c = yuVar;
    }

    @Override
    public final int b() {
        TL_iv.pageBlockCollage pageblockcollage = this.c.s;
        if (pageblockcollage == null) {
            return 0;
        }
        return pageblockcollage.items.size();
    }

    @Override
    public final int d(int i) {
        ArrayList<TL_iv.PageBlock> arrayList = this.c.s.items;
        if (!(arrayList.get((arrayList.size() - i) - 1) instanceof TL_iv.pageBlockPhoto)) {
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(pd9 pd9Var, int i) {
        yu yuVar = this.c;
        xu xuVar = yuVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = yuVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = pd9Var.f;
        View view = pd9Var.a;
        if (i2 != 0) {
            jw jwVar = (jw) view;
            jwVar.U = (l87) xuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            jwVar.b(pageblockvideo, (kw) yuVar.y.E.f(pageblockvideo.video_id), false, true);
            return;
        }
        ov ovVar = (ov) view;
        ovVar.S = (l87) xuVar.b.get(pageBlock);
        ovVar.a((TL_iv.pageBlockPhoto) pageBlock, yuVar.x.F.cached_page, false, true);
    }

    @Override
    public final pd9 x(ViewGroup viewGroup, int i) {
        View ovVar;
        yu yuVar = this.c;
        px pxVar = yuVar.x;
        o oVar = yuVar.y;
        if (i != 0) {
            ovVar = new jw(yuVar.getContext(), oVar, pxVar, 2);
        } else {
            ovVar = new ov(yuVar.getContext(), oVar, pxVar, 2);
        }
        return new pd9(ovVar);
    }
}
