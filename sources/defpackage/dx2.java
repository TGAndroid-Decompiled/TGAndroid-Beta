package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class dx2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public dx2(Object obj, long j, byte b) {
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
                px2 px2Var = (px2) obj;
                ArrayList arrayList = px2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        px2Var.h = true;
                        if (!arrayList.isEmpty() && px2Var.r) {
                            px2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        px2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        px2Var.getUserConfig().u(false);
                        am.f3(new uw2(px2Var, (byte) 7));
                        if (o21.a) {
                            lf4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    px2Var.getUserConfig().h = contacts_contacts.saved_count;
                    px2Var.getUserConfig().u(false);
                    am.f3(new fx2(px2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                pi6 pi6Var = (pi6) obj;
                if (tLObject != null) {
                    am.f3(new sg2(pi6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                dj6 dj6Var = (dj6) obj;
                if (tL_error == null) {
                    am.f3(new sg2(dj6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                am.f3(new jv6((b1a) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                l5a l5aVar = (l5a) obj;
                if (j != 0) {
                    l5aVar.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 5:
                ifa ifaVar = (ifa) obj;
                if (tL_error == null) {
                    ifaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ifaVar.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 6:
                am.f3(new tdb((meb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                z6c z6cVar = (z6c) obj;
                z6cVar.getClass();
                am.f3(new tdb(z6cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
