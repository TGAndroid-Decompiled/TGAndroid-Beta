package defpackage;

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
public final class kqb implements nd {
    public final byte a;
    public final mqb b;

    public kqb(mqb mqbVar, byte b) {
        this.a = b;
        this.b = mqbVar;
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        mqb mqbVar = this.b;
        switch (b) {
            case 0:
                mqbVar.a();
                return;
            case 1:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(mqbVar.getContext());
                String M0 = qf6.M0(2131743615, null);
                qd qdVar2 = alertDialog$Builder.a;
                qdVar2.U = M0;
                qdVar2.S = qf6.M0(2131689472, null);
                alertDialog$Builder.j(qf6.M0(2131751609, null), new kqb(mqbVar, (byte) 2));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.o();
                return;
            default:
                qd qdVar3 = new qd(3, null, mqbVar.getContext());
                qdVar3.j0 = false;
                TL_account.deleteAccount deleteaccount = new TL_account.deleteAccount();
                deleteaccount.reason = "Decline ToS update";
                ConnectionsManager.getInstance(mqbVar.d).sendRequest(deleteaccount, new zxa(mqbVar, qdVar3, (byte) 12));
                qdVar3.show();
                return;
        }
    }
}
