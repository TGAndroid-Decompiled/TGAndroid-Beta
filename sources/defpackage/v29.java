package defpackage;

import android.content.Context;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
public final class v29 implements ui3 {
    public final e a;
    public final Context b;
    public final p19 c;

    public v29(p19 p19Var, e eVar, Context context) {
        this.c = p19Var;
        this.a = eVar;
        this.b = context;
    }

    @Override
    public final void k(yi3 yi3Var) {
        e eVar = this.a;
        if (eVar.getMessagesController().S1().J(yi3Var.getDialogId())) {
            eVar.getOrCreateStoryViewer().getClass();
            eVar.getOrCreateStoryViewer().H(eVar.getContext(), yi3Var.getDialogId(), new fgb(this.c));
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
        xfb S1 = eVar.getMessagesController().S1();
        ArrayList arrayList = S1.h;
        if (arrayList.isEmpty()) {
            return;
        }
        if (S1.D(0, gj3.n(((flc) arrayList.get(0)).peer)) != 0) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < arrayList.size(); i++) {
            long n = gj3.n(((flc) arrayList.get(i)).peer);
            if (!z || S1.D(0, n) != 0) {
                arrayList2.add(Long.valueOf(n));
            }
        }
        eVar.getOrCreateStoryViewer().K(this.b, null, arrayList2, 0, null, null, new fgb(this.c), false);
    }

    @Override
    public final void o(yi3 yi3Var) {
    }

    @Override
    public final void u(yi3 yi3Var) {
    }

    @Override
    public final void v(yi3 yi3Var) {
    }
}
