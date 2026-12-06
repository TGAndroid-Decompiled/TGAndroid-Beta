package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class tz8 implements oh3 {
    public final e a;
    public final Context b;
    public final ly8 c;

    public tz8(ly8 ly8Var, e eVar, Context context) {
        this.c = ly8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(sh3 sh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(sh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), sh3Var.getDialogId(), new deb(this.c));
        }
    }

    @Override
    public final boolean l() {
        return true;
    }

    @Override
    public final void s() {
        boolean z;
        e eVar = this.a;
        vdb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, ai3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = ai3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new deb(this.c), false);
    }

    @Override
    public final void o(sh3 sh3Var) {
    }

    @Override
    public final void v(sh3 sh3Var) {
    }

    @Override
    public final void w(sh3 sh3Var) {
    }
}
