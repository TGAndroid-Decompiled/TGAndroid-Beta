package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.l;
public final class sv extends of9 {
    public final vv c;

    public sv(vv vvVar) {
        this.c = vvVar;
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
    public final void t(kg9 kg9Var, int i) {
        vv vvVar = this.c;
        uv uvVar = vvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = vvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = kg9Var.f;
        View view = kg9Var.a;
        if (i2 != 0) {
            gx gxVar = (gx) view;
            gxVar.a0 = (oa7) uvVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            gxVar.b(pageblockvideo, (hx) vvVar.y.H.f(pageblockvideo.video_id), false, true);
            return;
        }
        lw lwVar = (lw) view;
        lwVar.V = (oa7) uvVar.b.get(pageBlock);
        lwVar.a((TL_iv.pageBlockPhoto) pageBlock, vvVar.x.I.cached_page, false, true);
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        View lwVar;
        vv vvVar = this.c;
        my myVar = vvVar.x;
        l lVar = vvVar.y;
        if (i != 0) {
            lwVar = new gx(vvVar.getContext(), lVar, myVar, 2);
        } else {
            lwVar = new lw(vvVar.getContext(), lVar, myVar, 2);
        }
        return new kg9(lwVar);
    }
}
