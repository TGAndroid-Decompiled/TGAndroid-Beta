package defpackage;

import android.view.View;
public final class i9c implements View.OnClickListener {
    public final bac a;

    public i9c(bac bacVar) {
        this.a = bacVar;
    }

    @Override
    public final void onClick(View view) {
        bac bacVar = this.a;
        if (bacVar.N) {
            dk.g0(bacVar, -bacVar.a, null, bacVar.f(), null, false, bacVar.K, new mg1(this, (byte) 7), bacVar.getResourceProvider());
            return;
        }
        bacVar.getMessagesController().k(bacVar.a, bacVar.getUserConfig().f(), null, bacVar, false, new ns4(bacVar, (byte) 3), new d9c(bacVar));
        sv7.e().k(sv7.N4, new Object[0]);
        bacVar.T0(false);
    }
}
