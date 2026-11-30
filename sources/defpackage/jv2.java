package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class jv2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public jv2(Object obj, long j, byte b) {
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
                wv2 wv2Var = (wv2) obj;
                ArrayList arrayList = wv2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        wv2Var.h = true;
                        if (!arrayList.isEmpty() && wv2Var.r) {
                            wv2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        wv2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        wv2Var.getUserConfig().u(false);
                        hl.d3(new av2(wv2Var, (byte) 7));
                        if (g11.a) {
                            ed4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    wv2Var.getUserConfig().h = contacts_contacts.saved_count;
                    wv2Var.getUserConfig().u(false);
                    hl.d3(new lv2((byte) 0, 0, contacts_contacts.contacts, wv2Var, contacts_contacts.users));
                    return;
                }
                return;
            case 1:
                df6 df6Var = (df6) obj;
                if (tLObject != null) {
                    hl.d3(new ef2(df6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                rf6 rf6Var = (rf6) obj;
                if (tL_error == null) {
                    hl.d3(new ef2(rf6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                hl.d3(new is6((ex9) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                o1a o1aVar = (o1a) obj;
                if (j != 0) {
                    o1aVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                kba kbaVar = (kba) obj;
                if (tL_error == null) {
                    kbaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    kbaVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                hl.d3(new g9b((z9b) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                p2c p2cVar = (p2c) obj;
                p2cVar.getClass();
                hl.d3(new g9b(p2cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
