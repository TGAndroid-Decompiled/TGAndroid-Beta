package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class gv extends gi9 {
    public final jv c;

    public gv(jv jvVar) {
        this.c = jvVar;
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
    public final void t(cj9 cj9Var, int i) {
        jv jvVar = this.c;
        iv ivVar = jvVar.w;
        ArrayList<TL_iv.PageBlock> arrayList = jvVar.s.items;
        TL_iv.PageBlock pageBlock = arrayList.get((arrayList.size() - i) - 1);
        int i2 = cj9Var.f;
        View view = cj9Var.a;
        if (i2 != 0) {
            uw uwVar = (uw) view;
            uwVar.U = (xb7) ivVar.b.get(pageBlock);
            TL_iv.pageBlockVideo pageblockvideo = (TL_iv.pageBlockVideo) pageBlock;
            uwVar.b(pageblockvideo, (vw) jvVar.y.E.f(pageblockvideo.video_id), false, true);
            return;
        }
        zv zvVar = (zv) view;
        zvVar.S = (xb7) ivVar.b.get(pageBlock);
        zvVar.a((TL_iv.pageBlockPhoto) pageBlock, jvVar.x.F.cached_page, false, true);
    }

    @Override
    public final cj9 x(ViewGroup viewGroup, int i) {
        View zvVar;
        jv jvVar = this.c;
        ay ayVar = jvVar.x;
        o oVar = jvVar.y;
        if (i != 0) {
            zvVar = new uw(jvVar.getContext(), oVar, ayVar, 2);
        } else {
            zvVar = new zv(jvVar.getContext(), oVar, ayVar, 2);
        }
        return new cj9(zvVar);
    }
}
