package defpackage;

import android.content.Context;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
public final class pua implements te {
    public final byte a;
    public final zxa b;
    public final nxc c;

    public pua(zxa zxaVar, nxc nxcVar, byte b) {
        this.a = b;
        this.b = zxaVar;
        this.c = nxcVar;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        nxc nxcVar = this.c;
        zxa zxaVar = this.b;
        switch (b) {
            case 0:
                Context context = zxaVar.getContext();
                j4h.w(context, "https://fragment.com/gift/" + nxcVar.slug, false);
                return;
            default:
                t11 h = bfVar.h(-1, true, true);
                h.d();
                ?? tLMethod = new TLMethod();
                tLMethod.stargift = zxaVar.u1();
                tLMethod.resell_amount = zbi.b(0L);
                ConnectionsManager.getInstance(zxaVar.a).sendRequest(tLMethod, new z78(zxaVar, h, nxcVar, (byte) 19));
                return;
        }
    }
}
