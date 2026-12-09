package defpackage;

import android.view.View;
public final class m7c implements View.OnClickListener {
    public final f8c a;

    public m7c(f8c f8cVar) {
        this.a = f8cVar;
    }

    @Override
    public final void onClick(View view) {
        f8c f8cVar = this.a;
        if (f8cVar.N) {
            dk.g0(f8cVar, -f8cVar.a, null, f8cVar.f(), null, false, f8cVar.K, new kg1(this, (byte) 7), f8cVar.getResourceProvider());
            return;
        }
        f8cVar.getMessagesController().k(f8cVar.a, f8cVar.getUserConfig().f(), null, f8cVar, false, new zr4(f8cVar, (byte) 3), new h7c(f8cVar));
        dv7.e().k(dv7.N4, new Object[0]);
        f8cVar.S0(false);
    }
}
