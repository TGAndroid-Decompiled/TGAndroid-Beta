package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class fx2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public fx2(Object obj, long j, byte b) {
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
                sx2 sx2Var = (sx2) obj;
                ArrayList arrayList = sx2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        sx2Var.h = true;
                        if (!arrayList.isEmpty() && sx2Var.r) {
                            sx2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        sx2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        sx2Var.getUserConfig().u(false);
                        bm.f3(new ww2(sx2Var, (byte) 7));
                        if (o21.a) {
                            mf4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    sx2Var.getUserConfig().h = contacts_contacts.saved_count;
                    sx2Var.getUserConfig().u(false);
                    bm.f3(new hx2(sx2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                qi6 qi6Var = (qi6) obj;
                if (tLObject != null) {
                    bm.f3(new tg2(qi6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                ej6 ej6Var = (ej6) obj;
                if (tL_error == null) {
                    bm.f3(new tg2(ej6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                bm.f3(new vv6((k1a) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                t5a t5aVar = (t5a) obj;
                if (j != 0) {
                    t5aVar.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 5:
                qfa qfaVar = (qfa) obj;
                if (tL_error == null) {
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    qfaVar.getMessagesStorage().s1(j);
                    return;
                }
                return;
            case 6:
                bm.f3(new ydb((reb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                f7c f7cVar = (f7c) obj;
                f7cVar.getClass();
                bm.f3(new ydb(f7cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
