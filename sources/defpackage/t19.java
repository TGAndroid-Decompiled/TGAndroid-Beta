package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class t19 implements fi3 {
    public final e a;
    public final Context b;
    public final l09 c;

    public t19(l09 l09Var, e eVar, Context context) {
        this.c = l09Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(ji3 ji3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(ji3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ji3Var.getDialogId(), new ggb(this.c));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void r() {
        boolean z;
        e eVar = this.a;
        yfb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, ri3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ri3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new ggb(this.c), false);
    }

    @Override
    public final void o(ji3 ji3Var) {
    }

    @Override
    public final void u(ji3 ji3Var) {
    }

    @Override
    public final void v(ji3 ji3Var) {
    }
}
