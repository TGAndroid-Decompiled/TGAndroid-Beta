package defpackage;

import android.view.View;
public final class c4c implements View.OnClickListener {
    public final w4c a;

    public c4c(w4c w4cVar) {
        this.a = w4cVar;
    }

    @Override
    public final void onClick(View view) {
        w4c w4cVar = this.a;
        if (w4cVar.N) {
            ij.g0(w4cVar, -w4cVar.a, null, w4cVar.f(), null, false, w4cVar.K, new nf1(this, (byte) 7), w4cVar.getResourceProvider());
            return;
        }
        w4cVar.getMessagesController().k(w4cVar.a, w4cVar.getUserConfig().f(), null, w4cVar, false, new pq4(w4cVar, (byte) 3), new x3c(w4cVar));
        nr7.e().k(nr7.L4, new Object[0]);
        w4cVar.R0(false);
    }
}
