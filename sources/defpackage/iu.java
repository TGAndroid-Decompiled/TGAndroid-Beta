package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class iu extends yb9 {
    public final lu c;

    public iu(lu luVar) {
        this.c = luVar;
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
    public final void t(vc9 vc9Var, int i) {
        lu luVar = this.c;
        ku kuVar = luVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = luVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = vc9Var.f;
        View view = vc9Var.a;
        if (i2 != 0) {
            wv wvVar = (wv) view;
            wvVar.U = (r77) kuVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wvVar.b(pageblockvideo, (xv) luVar.y.E.f(pageblockvideo.video_id), false, true);
            return;
        }
        bv bvVar = (bv) view;
        bvVar.S = (r77) kuVar.b.get(pageBlock);
        bvVar.a((TL_iv.pageBlockPhoto) pageBlock, luVar.x.F.cached_page, false, true);
    }

    @Override
    public final vc9 x(ViewGroup viewGroup, int i) {
        View bvVar;
        lu luVar = this.c;
        cx cxVar = luVar.x;
        o oVar = luVar.y;
        if (i != 0) {
            bvVar = new wv(luVar.getContext(), oVar, cxVar, 2);
        } else {
            bvVar = new bv(luVar.getContext(), oVar, cxVar, 2);
        }
        return new vc9(bvVar);
    }
}
