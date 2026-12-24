package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class k39 implements ei3 {
    public final e a;
    public final Context b;
    public final d29 c;

    public k39(d29 d29Var, e eVar, Context context) {
        this.c = d29Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(ii3 ii3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().Q1().J(ii3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), ii3Var.getDialogId(), new gib(this.c));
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
        yhb Q1 = eVar.getMessagesController().Q1();
        ArrayList arrayList = Q1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (Q1.D(0, qi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = qi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || Q1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new gib(this.c), false);
    }

    @Override
    public final void o(ii3 ii3Var) {
    }

    @Override
    public final void u(ii3 ii3Var) {
    }

    @Override
    public final void v(ii3 ii3Var) {
    }
}
