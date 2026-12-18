package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
public final class r89 implements uk3 {
    public final e a;
    public final Context b;
    public final i79 c;

    public r89(i79 i79Var, e eVar, Context context) {
        this.c = i79Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(yk3 yk3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().O1().J(yk3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yk3Var.getDialogId(), new dob(this.c));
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
        vnb O1 = eVar.getMessagesController().O1();
        ArrayList arrayList = O1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (O1.D(0, gl3.n(((TL_stories.PeerStories) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gl3.n(((TL_stories.PeerStories) arrayList.get(i)).peer);
            if (!z || O1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new dob(this.c), false);
    }

    @Override
    public final void o(yk3 yk3Var) {
    }

    @Override
    public final void u(yk3 yk3Var) {
    }

    @Override
    public final void v(yk3 yk3Var) {
    }
}
