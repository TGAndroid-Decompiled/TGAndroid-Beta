package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class cw2 implements RequestDelegate {
    public final byte a;
    public final long b;
    public final Object c;

    public cw2(Object obj, long j, byte b) {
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
                pw2 pw2Var = (pw2) obj;
                ArrayList arrayList = pw2Var.x;
                if (tL_error == null) {
                    TLRPC.contacts_Contacts contacts_contacts = (TLRPC.contacts_Contacts) tLObject;
                    if (j != 0 && (contacts_contacts instanceof TLRPC.TL_contacts_contactsNotModified)) {
                        pw2Var.h = true;
                        if (!arrayList.isEmpty() && pw2Var.r) {
                            pw2Var.c(arrayList, null, null, null);
                            arrayList.clear();
                        }
                        pw2Var.getUserConfig().r = (int) (System.currentTimeMillis() / 1000);
                        pw2Var.getUserConfig().u(false);
                        gl.d3(new tv2(pw2Var, (byte) 7));
                        if (r11.a) {
                            ae4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    pw2Var.getUserConfig().h = contacts_contacts.saved_count;
                    pw2Var.getUserConfig().u(false);
                    gl.d3(new ew2((byte) 0, 0, contacts_contacts.contacts, pw2Var, contacts_contacts.users));
                    return;
                }
                return;
            case 1:
                bg6 bg6Var = (bg6) obj;
                if (tLObject != null) {
                    gl.d3(new xf2(bg6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                pg6 pg6Var = (pg6) obj;
                if (tL_error == null) {
                    gl.d3(new xf2(pg6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                gl.d3(new gt6((gy9) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                q2a q2aVar = (q2a) obj;
                if (j != 0) {
                    q2aVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                nca ncaVar = (nca) obj;
                if (tL_error == null) {
                    ncaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ncaVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                gl.d3(new kab((dbb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                v3c v3cVar = (v3c) obj;
                v3cVar.getClass();
                gl.d3(new kab(v3cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
