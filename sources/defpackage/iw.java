package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class iw extends zo9 {
    public final lw c;

    public iw(lw lwVar) {
        this.c = lwVar;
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
    public final void t(vp9 vp9Var, int i) {
        lw lwVar = this.c;
        kw kwVar = lwVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = lwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = vp9Var.f;
        View view = vp9Var.a;
        if (i2 != 0) {
            wx wxVar = (wx) view;
            wxVar.a0 = (xh7) kwVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wxVar.b(pageblockvideo, (xx) lwVar.y.H.f(pageblockvideo.video_id), false, true);
            return;
        }
        bx bxVar = (bx) view;
        bxVar.V = (xh7) kwVar.b.get(pageBlock);
        bxVar.a((TL_iv.pageBlockPhoto) pageBlock, lwVar.x.I.cached_page, false, true);
    }

    @Override
    public final vp9 x(ViewGroup viewGroup, int i) {
        View bxVar;
        lw lwVar = this.c;
        dz dzVar = lwVar.x;
        o oVar = lwVar.y;
        if (i != 0) {
            bxVar = new wx(lwVar.getContext(), oVar, dzVar, 2);
        } else {
            bxVar = new bx(lwVar.getContext(), oVar, dzVar, 2);
        }
        return new vp9(bxVar);
    }
}
