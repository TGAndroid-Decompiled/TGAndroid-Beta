package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class hie implements re {
    public final byte a;
    public final jie b;

    public hie(jie jieVar, byte b) {
        this.a = b;
        this.b = jieVar;
    }

    @Override
    public final void u(ze zeVar, int i) {
        byte b = this.a;
        jie jieVar = this.b;
        switch (b) {
            case 0:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(jieVar.getContext());
                String M0 = fj6.M0(2131743391, null);
                ze zeVar2 = alertDialog$Builder.a;
                zeVar2.X = M0;
                zeVar2.V = fj6.M0(2131689472, null);
                alertDialog$Builder.j(fj6.M0(2131751575, null), new hie(jieVar, (byte) 2));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.o();
                return;
            case 1:
                jieVar.a();
                return;
            default:
                ze zeVar3 = new ze(3, null, jieVar.getContext());
                zeVar3.m0 = false;
                ?? tLMethod = new TLMethod();
                tLMethod.reason = "Decline ToS update";
                ConnectionsManager.getInstance(jieVar.e).sendRequest(tLMethod, new sua(jieVar, zeVar3, (byte) 16));
                zeVar3.show();
                return;
        }
    }
}
