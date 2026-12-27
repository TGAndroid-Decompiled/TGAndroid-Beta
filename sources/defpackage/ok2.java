package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.ActionBar.e;
public final class ok2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public ok2(b03 b03Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = b03Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        switch (this.a) {
            case 0:
                uk2 uk2Var = (uk2) this.d;
                uk2Var.getClass();
                an.h3(new hoa(uk2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                b03 b03Var = (b03) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    b03Var.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    at7 messagesStorage = b03Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new k71(messagesStorage, arrayList, (byte) 22));
                    }
                    Utilities.h.b(new qz2(b03Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            b03Var.getMessagesStorage().e(user.phone, "");
                            yz2 yz2Var = (yz2) b03Var.d0.get(user.phone);
                            if (yz2Var != null && (indexOf = yz2Var.g.indexOf(user.phone)) != -1) {
                                yz2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    an.h3(new fi(b03Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                ie7 ie7Var = (ie7) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                v8d v8dVar = (v8d) this.b;
                if (tL_error == null) {
                    kq7.w1(ie7Var.k).f4((TLRPC.TL_updates) tLObject, false);
                }
                an.h3(new hoa(ie7Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, v8dVar));
                return;
            case 3:
                an.h3(new roa((wpa) this.d, tLObject, (jad) this.e, (rx1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                wpa wpaVar = (wpa) this.d;
                boolean z3 = this.c;
                vh7 vh7Var = (vh7) this.e;
                a5d a5dVar = (a5d) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && vh7Var != null) {
                        vh7Var.B2 = true;
                    }
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new rv1(wpaVar, vh7Var));
                    return;
                }
                if (jl4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    io7 io7Var = new io7(wpaVar, a5dVar, vh7Var, eVar, z3);
                    if (vh7Var != null && (tL_inputRichMessage = a5dVar.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = jl4.c(str2);
                            wpaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), io7Var}, vh7Var);
                            return;
                        }
                    }
                }
                an.h3(new tja(wpaVar, vh7Var, (byte) 4));
                if (eVar != null) {
                    an.h3(new dpa(wpaVar, tL_error, eVar, a5dVar, (byte) 0));
                    return;
                }
                return;
            case 5:
                Utilities.d.b(new hoa((c4b) this.d, tLObject, (TL_account.inputSimStatus) this.e, (rx9) this.b, tL_error, this.c, (String) this.f));
                return;
            default:
                an.h3(new hoa((ybe) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public ok2(ie7 ie7Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, v8d v8dVar) {
        this.a = (byte) 2;
        this.d = ie7Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = v8dVar;
    }

    public ok2(wpa wpaVar, jad jadVar, rx1 rx1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = wpaVar;
        this.e = jadVar;
        this.b = rx1Var;
        this.f = str;
        this.c = z;
    }

    public ok2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public ok2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
