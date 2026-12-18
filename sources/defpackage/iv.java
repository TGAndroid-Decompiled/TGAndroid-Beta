package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class iv extends gn9 {
    public final lv c;

    public iv(lv lvVar) {
        this.c = lvVar;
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
    public final void t(co9 co9Var, int i) {
        lv lvVar = this.c;
        kv kvVar = lvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = lvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = co9Var.f;
        View view = co9Var.a;
        if (i2 != 0) {
            ww wwVar = (ww) view;
            wwVar.a0 = (mg7) kvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            wwVar.b(pageblockvideo, (xw) lvVar.y.H.f(pageblockvideo.video_id), false, true);
            return;
        }
        bw bwVar = (bw) view;
        bwVar.V = (mg7) kvVar.b.get(pageBlock);
        bwVar.a((TL_iv.pageBlockPhoto) pageBlock, lvVar.x.I.cached_page, false, true);
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        View bwVar;
        lv lvVar = this.c;
        dy dyVar = lvVar.x;
        o oVar = lvVar.y;
        if (i != 0) {
            bwVar = new ww(lvVar.getContext(), oVar, dyVar, 2);
        } else {
            bwVar = new bw(lvVar.getContext(), oVar, dyVar, 2);
        }
        return new co9(bwVar);
    }
}
