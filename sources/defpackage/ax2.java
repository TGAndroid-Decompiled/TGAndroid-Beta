package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class ax2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public ax2(Object obj, long j, byte b) {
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
                nx2 nx2Var = (nx2) obj;
                ArrayList arrayList = nx2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        nx2Var.h = true;
                        if (!arrayList.isEmpty() && nx2Var.r) {
                            nx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        nx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        nx2Var.getUserConfig().u(false);
                        ul.e3(new rw2(nx2Var, (byte) 7));
                        if (j21.a) {
                            if4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    nx2Var.getUserConfig().h = contacts_contacts.saved_count;
                    nx2Var.getUserConfig().u(false);
                    ul.e3(new cx2(nx2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                lh6 lh6Var = (lh6) obj;
                if (tLObject != null) {
                    ul.e3(new pg2(lh6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                zh6 zh6Var = (zh6) obj;
                if (tL_error == null) {
                    ul.e3(new pg2(zh6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                ul.e3(new qu6((p0a) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                z4a z4aVar = (z4a) obj;
                if (j != 0) {
                    z4aVar.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 5:
                vea veaVar = (vea) obj;
                if (tL_error == null) {
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    veaVar.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 6:
                ul.e3(new cdb((vdb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                l6c l6cVar = (l6c) obj;
                l6cVar.getClass();
                ul.e3(new cdb(l6cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
