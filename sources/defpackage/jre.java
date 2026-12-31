package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class jre implements te {
    public final byte a;
    public final lre b;

    public jre(lre lreVar, byte b) {
        this.a = b;
        this.b = lreVar;
    }

    @Override
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        lre lreVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(lreVar.getContext());
                String M0 = rf6.M0(2131743389, null);
                bf bfVar2 = alertDialog$Builder.a;
                bfVar2.X = M0;
                bfVar2.V = rf6.M0(2131689472, null);
                alertDialog$Builder.j(rf6.M0(2131751575, null), new jre(lreVar, (byte) 2));
                alertDialog$Builder.g(rf6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                lreVar.a();
                return;
            default:
                bf bfVar3 = new bf(3, null, lreVar.getContext());
                bfVar3.m0 = false;
                ?? tLMethod = new TLMethod();
                tLMethod.reason = "Decline ToS update";
                ConnectionsManager.getInstance(lreVar.e).sendRequest(tLMethod, new boa(lreVar, bfVar3, (byte) 16));
                bfVar3.show();
                return;
        }
    }
}
