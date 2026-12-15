package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class qx2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public qx2(Object obj, long j, byte b) {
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
                by2 by2Var = (by2) obj;
                ArrayList arrayList = by2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        by2Var.h = true;
                        if (!arrayList.isEmpty() && by2Var.r) {
                            by2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        by2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        by2Var.getUserConfig().u(false);
                        bm.f3(new hx2(by2Var, (byte) 7));
                        if (o21.a) {
                            bg4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    by2Var.getUserConfig().h = contacts_contacts.saved_count;
                    by2Var.getUserConfig().u(false);
                    bm.f3(new sx2(by2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                nj6 nj6Var = (nj6) obj;
                if (tLObject != null) {
                    bm.f3(new bh2(nj6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                bk6 bk6Var = (bk6) obj;
                if (tL_error == null) {
                    bm.f3(new bh2(bk6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                bm.f3(new hw6((k2a) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                s6a s6aVar = (s6a) obj;
                if (j != 0) {
                    s6aVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                qga qgaVar = (qga) obj;
                if (tL_error == null) {
                    qgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    qgaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                bm.f3(new ifb((bgb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                z8c z8cVar = (z8c) obj;
                z8cVar.getClass();
                bm.f3(new ifb(z8cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
