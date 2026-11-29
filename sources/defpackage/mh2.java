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
public final class mh2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public mh2(sh2 sh2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = sh2Var;
        this.e = iArr;
        this.b = arrayList;
        this.c = z;
        this.f = user;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int indexOf;
        TL_iv.TL_inputRichMessage tL_inputRichMessage;
        switch (this.a) {
            case 0:
                sh2 sh2Var = (sh2) this.d;
                sh2Var.getClass();
                hm.c3(new v8a(sh2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                rw2 rw2Var = (rw2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    rw2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    nh7 messagesStorage = rw2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.c(new q51(messagesStorage, arrayList, (byte) 18));
                    }
                    Utilities.h.c(new fw2(rw2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            rw2Var.getMessagesStorage().e(user.phone, "");
                            ow2 ow2Var = (ow2) rw2Var.a0.get(user.phone);
                            if (ow2Var != null && (indexOf = ow2Var.g.indexOf(user.phone)) != -1) {
                                ow2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    hm.c3(new lh(rw2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                c37 c37Var = (c37) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ye7.t1(c37Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                hm.c3(new v8a(c37Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                hm.c3(new q9a((jaa) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (zv1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                jaa jaaVar = (jaa) this.d;
                boolean z3 = this.c;
                s67 s67Var = (s67) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && s67Var != null) {
                        s67Var.A2 = true;
                    }
                    jaaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    hm.c3(new bu1(jaaVar, s67Var));
                    return;
                }
                if (ae4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    zc7 zc7Var = new zc7(jaaVar, tL_messages_editMessage, s67Var, eVar, z3);
                    if (s67Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = ae4.c(str2);
                            jaaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), zc7Var}, s67Var);
                            return;
                        }
                    }
                }
                hm.c3(new op9(jaaVar, s67Var, (byte) 26));
                if (eVar != null) {
                    hm.c3(new r9a(jaaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                hm.c3(new v8a((rac) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public mh2(rw2 rw2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = rw2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public mh2(c37 c37Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = c37Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public mh2(jaa jaaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, zv1 zv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = jaaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = zv1Var;
        this.f = str;
        this.c = z;
    }

    public mh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
