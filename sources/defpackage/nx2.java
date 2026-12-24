package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class nx2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public nx2(Object obj, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        long j = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yx2 yx2Var = (yx2) obj;
                ArrayList arrayList = yx2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        yx2Var.h = true;
                        if (!arrayList.isEmpty() && yx2Var.r) {
                            yx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        yx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        yx2Var.getUserConfig().u(false);
                        bm.g3(new ex2(yx2Var, (byte) 7));
                        if (l21.a) {
                            zf4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    yx2Var.getUserConfig().h = contacts_contacts.saved_count;
                    yx2Var.getUserConfig().u(false);
                    bm.g3(new px2(yx2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                ck6 ck6Var = (ck6) obj;
                if (tLObject != null) {
                    bm.g3(new bh2(ck6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                qk6 qk6Var = (qk6) obj;
                if (tL_error == null) {
                    bm.g3(new bh2(qk6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                bm.g3(new kx6((h4a) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                q8a q8aVar = (q8a) obj;
                if (j != 0) {
                    q8aVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                pia piaVar = (pia) obj;
                if (tL_error == null) {
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    piaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                bm.g3(new fhb((yhb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                sbc sbcVar = (sbc) obj;
                sbcVar.getClass();
                bm.g3(new fhb(sbcVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
