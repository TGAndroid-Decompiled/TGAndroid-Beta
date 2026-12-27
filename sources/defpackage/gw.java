package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class gw extends to9 {
    public final jw c;

    public gw(jw jwVar) {
        this.c = jwVar;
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
    public final void t(pp9 pp9Var, int i) {
        jw jwVar = this.c;
        iw iwVar = jwVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = jwVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = pp9Var.f;
        View view = pp9Var.a;
        if (i2 != 0) {
            ux uxVar = (ux) view;
            uxVar.a0 = (nh7) iwVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uxVar.b(pageblockvideo, (vx) jwVar.y.H.f(pageblockvideo.video_id), false, true);
            return;
        }
        zw zwVar = (zw) view;
        zwVar.V = (nh7) iwVar.b.get(pageBlock);
        zwVar.a((TL_iv.pageBlockPhoto) pageBlock, jwVar.x.I.cached_page, false, true);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        View zwVar;
        jw jwVar = this.c;
        bz bzVar = jwVar.x;
        o oVar = jwVar.y;
        if (i != 0) {
            zwVar = new ux(jwVar.getContext(), oVar, bzVar, 2);
        } else {
            zwVar = new zw(jwVar.getContext(), oVar, bzVar, 2);
        }
        return new pp9(zwVar);
    }
}
