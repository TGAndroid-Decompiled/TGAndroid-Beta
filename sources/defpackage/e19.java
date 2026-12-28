package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class e19 implements ti3 {
    public final e a;
    public final Context b;
    public final yz8 c;

    public e19(yz8 yz8Var, e eVar, Context context) {
        this.c = yz8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(xi3 xi3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(xi3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), xi3Var.getDialogId(), new leb(this.c));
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
        deb S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, fj3.n(((nic) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = fj3.n(((nic) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new leb(this.c), false);
    }

    @Override
    public final void o(xi3 xi3Var) {
    }

    @Override
    public final void u(xi3 xi3Var) {
    }

    @Override
    public final void v(xi3 xi3Var) {
    }
}
