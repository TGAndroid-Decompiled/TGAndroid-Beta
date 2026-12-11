package defpackage;

import android.view.View;
public final class g7c implements View.OnClickListener {
    public final z7c a;

    public g7c(z7c z7cVar) {
        this.a = z7cVar;
    }

    @Override
    public final void onClick(View view) {
        z7c z7cVar = this.a;
        if (z7cVar.N) {
            ck.g0(z7cVar, -z7cVar.a, null, z7cVar.f(), null, false, z7cVar.K, new ig1(this, (byte) 7), z7cVar.getResourceProvider());
            return;
        }
        z7cVar.getMessagesController().k(z7cVar.a, z7cVar.getUserConfig().f(), null, z7cVar, false, new xr4(z7cVar, (byte) 3), new b7c(z7cVar));
        ru7.e().k(ru7.N4, new Object[0]);
        z7cVar.T0(false);
    }
}
