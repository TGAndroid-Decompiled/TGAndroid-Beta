package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class jz8 implements ih3 {
    public final e a;
    public final Context b;
    public final cy8 c;

    public jz8(cy8 cy8Var, e eVar, Context context) {
        this.c = cy8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(mh3 mh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(mh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), mh3Var.getDialogId(), new udb(this.c));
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
        mdb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, uh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = uh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new udb(this.c), false);
    }

    @Override
    public final void o(mh3 mh3Var) {
    }

    @Override
    public final void u(mh3 mh3Var) {
    }

    @Override
    public final void v(mh3 mh3Var) {
    }
}
