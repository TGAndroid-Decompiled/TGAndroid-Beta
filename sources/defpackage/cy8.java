package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class cy8 implements jh3 {
    public final e a;
    public final Context b;
    public final ww8 c;

    public cy8(ww8 ww8Var, e eVar, Context context) {
        this.c = ww8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(nh3 nh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(nh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), nh3Var.getDialogId(), new fcb(this.c));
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
        xbb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, vh3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = vh3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new fcb(this.c), false);
    }

    @Override
    public final void o(nh3 nh3Var) {
    }

    @Override
    public final void u(nh3 nh3Var) {
    }

    @Override
    public final void v(nh3 nh3Var) {
    }
}
