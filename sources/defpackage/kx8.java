package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class kx8 implements pg3 {
    public final e a;
    public final Context b;
    public final fw8 c;

    public kx8(fw8 fw8Var, e eVar, Context context) {
        this.c = fw8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(tg3 tg3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(tg3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), tg3Var.getDialogId(), new mbb(this.c));
        }
    }

    @Override
    public final boolean m() {
        return true;
    }

    @Override
    public final void r() {
        boolean z;
        e eVar = this.a;
        ebb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, bh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = bh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new mbb(this.c), false);
    }

    @Override
    public final void o(tg3 tg3Var) {
    }

    @Override
    public final void u(tg3 tg3Var) {
    }

    @Override
    public final void w(tg3 tg3Var) {
    }
}
