package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class uy2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public uy2(Object obj, long j, byte b) {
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
                gz2 gz2Var = (gz2) obj;
                ArrayList arrayList = gz2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        gz2Var.h = true;
                        if (!arrayList.isEmpty() && gz2Var.r) {
                            gz2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        gz2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        gz2Var.getUserConfig().u(false);
                        cm.f3(new ly2(gz2Var, (byte) 7));
                        if (g31.a) {
                            pj4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    gz2Var.getUserConfig().h = contacts_contacts.saved_count;
                    gz2Var.getUserConfig().u(false);
                    cm.f3(new wy2(gz2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                vo6 vo6Var = (vo6) obj;
                if (tLObject != null) {
                    cm.f3(new xn6(vo6Var, tLObject, this.b, (byte) 0));
                    return;
                }
                return;
            case 2:
                jp6 jp6Var = (jp6) obj;
                if (tL_error == null) {
                    cm.f3(new ei2(jp6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                cm.f3(new xn6((caa) obj, tLObject, this.b, (byte) 29));
                return;
            case 4:
                lea leaVar = (lea) obj;
                if (j != 0) {
                    leaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 5:
                noa noaVar = (noa) obj;
                if (tL_error == null) {
                    noaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    noaVar.getMessagesStorage().u1(j);
                    return;
                }
                return;
            case 6:
                cm.f3(new exa((vnb) obj, this.b, tLObject, (byte) 5));
                return;
            default:
                khc khcVar = (khc) obj;
                khcVar.getClass();
                cm.f3(new exa(khcVar, this.b, tLObject, (byte) 12));
                return;
        }
    }
}
