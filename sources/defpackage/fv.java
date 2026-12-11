package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class fv extends df9 {
    public final iv c;

    public fv(iv ivVar) {
        this.c = ivVar;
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
    public final void t(zf9 zf9Var, int i) {
        iv ivVar = this.c;
        hv hvVar = ivVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = ivVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = zf9Var.f;
        View view = zf9Var.a;
        if (i2 != 0) {
            tw twVar = (tw) view;
            twVar.U = (u97) hvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            twVar.b(pageblockvideo, (uw) ivVar.y.E.f(pageblockvideo.video_id), false, true);
            return;
        }
        yv yvVar = (yv) view;
        yvVar.S = (u97) hvVar.b.get(pageBlock);
        yvVar.a((TL_iv.pageBlockPhoto) pageBlock, ivVar.x.F.cached_page, false, true);
    }

    @Override
    public final zf9 x(ViewGroup viewGroup, int i) {
        View yvVar;
        iv ivVar = this.c;
        zx zxVar = ivVar.x;
        o oVar = ivVar.y;
        if (i != 0) {
            yvVar = new tw(ivVar.getContext(), oVar, zxVar, 2);
        } else {
            yvVar = new yv(ivVar.getContext(), oVar, zxVar, 2);
        }
        return new zf9(yvVar);
    }
}
