package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ew2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public ew2(Object obj, long j, byte b) {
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
                rw2 rw2Var = (rw2) obj;
                ArrayList arrayList = rw2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        rw2Var.h = true;
                        if (!arrayList.isEmpty() && rw2Var.r) {
                            rw2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        rw2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        rw2Var.getUserConfig().u(false);
                        hm.c3(new vv2(rw2Var, (byte) 7));
                        if (f21.a) {
                            fd4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    rw2Var.getUserConfig().h = contacts_contacts.saved_count;
                    rw2Var.getUserConfig().u(false);
                    hm.c3(new gw2(rw2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                te6 te6Var = (te6) obj;
                if (tLObject != null) {
                    hm.c3(new ag2(te6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                hf6 hf6Var = (hf6) obj;
                if (tL_error == null) {
                    hm.c3(new ag2(hf6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                hm.c3(new as6((gw9) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                p0a p0aVar = (p0a) obj;
                if (j != 0) {
                    p0aVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                jaa jaaVar = (jaa) obj;
                if (tL_error == null) {
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    jaaVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                hm.c3(new g8b((z8b) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                s1c s1cVar = (s1c) obj;
                s1cVar.getClass();
                hm.c3(new g8b(s1cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
