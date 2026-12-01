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
                            zd4.b("load contacts don't change");
                            return;
                        }
                        return;
                    }
                    pw2Var.getUserConfig().h = contacts_contacts.saved_count;
                    pw2Var.getUserConfig().u(false);
                    gl.d3(new ew2(pw2Var, contacts_contacts.users, 0, contacts_contacts.contacts, (byte) 0));
                    return;
                }
                return;
            case 1:
                ag6 ag6Var = (ag6) obj;
                if (tLObject != null) {
                    gl.d3(new xf2(ag6Var, tLObject, this.b, (byte) 28));
                    return;
                }
                return;
            case 2:
                og6 og6Var = (og6) obj;
                if (tL_error == null) {
                    gl.d3(new xf2(og6Var, this.b, tLObject, (byte) 1));
                    return;
                }
                return;
            case 3:
                gl.d3(new ft6((hy9) obj, tLObject, this.b, (byte) 24));
                return;
            case 4:
                r2a r2aVar = (r2a) obj;
                if (j != 0) {
                    r2aVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 5:
                oca ocaVar = (oca) obj;
                if (tL_error == null) {
                    ocaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                }
                if (j != 0) {
                    ocaVar.getMessagesStorage().r1(j);
                    return;
                }
                return;
            case 6:
                gl.d3(new lab((ebb) obj, this.b, tLObject, (byte) 0));
                return;
            default:
                x3c x3cVar = (x3c) obj;
                x3cVar.getClass();
                gl.d3(new lab(x3cVar, this.b, tLObject, (byte) 7));
                return;
        }
    }
}
