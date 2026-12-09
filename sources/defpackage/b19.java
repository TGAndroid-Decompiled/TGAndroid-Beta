package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class b19 implements uh3 {
    public final e a;
    public final Context b;
    public final tz8 c;

    public b19(tz8 tz8Var, e eVar, Context context) {
        this.c = tz8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(yh3 yh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(yh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yh3Var.getDialogId(), new zeb(this.c));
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
        reb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, gi3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gi3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new zeb(this.c), false);
    }

    @Override
    public final void o(yh3 yh3Var) {
    }

    @Override
    public final void v(yh3 yh3Var) {
    }

    @Override
    public final void w(yh3 yh3Var) {
    }
}
