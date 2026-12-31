package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class sx8 implements dh3 {
    public final e a;
    public final Context b;
    public final nw8 c;

    public sx8(nw8 nw8Var, e eVar, Context context) {
        this.c = nw8Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(hh3 hh3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(hh3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), hh3Var.getDialogId(), new b9b(this.c));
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
        t8b S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, nth.n(((qnc) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = nth.n(((qnc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new b9b(this.c), false);
    }

    @Override
    public final void o(hh3 hh3Var) {
    }

    @Override
    public final void u(hh3 hh3Var) {
    }

    @Override
    public final void v(hh3 hh3Var) {
    }
}
