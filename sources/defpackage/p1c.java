package defpackage;

import android.view.View;
public final class p1c implements View.OnClickListener {
    public final k2c a;

    public p1c(k2c k2cVar) {
        this.a = k2cVar;
    }

    @Override
    public final void onClick(View view) {
        k2c k2cVar = this.a;
        if (k2cVar.N) {
            ij.g0(k2cVar, -k2cVar.a, null, k2cVar.e(), null, false, k2cVar.K, new bf1(this, (byte) 7), k2cVar.getResourceProvider());
            return;
        }
        k2cVar.getMessagesController().k(k2cVar.a, k2cVar.getUserConfig().f(), null, k2cVar, false, new np4(k2cVar, (byte) 3), new j1c(k2cVar));
        ep7.e().k(ep7.L4, new Object[0]);
        k2cVar.R0(false);
    }
}
