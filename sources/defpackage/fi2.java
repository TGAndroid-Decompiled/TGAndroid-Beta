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
public final class fi2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public fi2(ki2 ki2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = ki2Var;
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
                ki2 ki2Var = (ki2) this.d;
                ki2Var.getClass();
                bm.f3(new bea(ki2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                sx2 sx2Var = (sx2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    sx2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ml7 messagesStorage = sx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new z51(messagesStorage, arrayList, (byte) 20));
                    }
                    Utilities.h.b(new gx2(sx2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            sx2Var.getMessagesStorage().e(user.phone, "");
                            px2 px2Var = (px2) sx2Var.a0.get(user.phone);
                            if (px2Var != null && (indexOf = px2Var.g.indexOf(user.phone)) != -1) {
                                px2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    bm.f3(new fh(sx2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                x67 x67Var = (x67) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    xi7.s1(x67Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                bm.f3(new bea(x67Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                bm.f3(new xea((qfa) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (kw1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                qfa qfaVar = (qfa) this.d;
                boolean z3 = this.c;
                pa7 pa7Var = (pa7) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && pa7Var != null) {
                        pa7Var.A2 = true;
                    }
                    qfaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new mu1(qfaVar, pa7Var));
                    return;
                }
                if (ig4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    vg7 vg7Var = new vg7(qfaVar, tL_messages_editMessage, pa7Var, eVar, z3);
                    if (pa7Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = ig4.c(str2);
                            qfaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), vg7Var}, pa7Var);
                            return;
                        }
                    }
                }
                bm.f3(new wx9(qfaVar, pa7Var, (byte) 18));
                if (eVar != null) {
                    bm.f3(new yea(qfaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new bea((fgc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public fi2(sx2 sx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = sx2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public fi2(x67 x67Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = x67Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public fi2(qfa qfaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, kw1 kw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = qfaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = kw1Var;
        this.f = str;
        this.c = z;
    }

    public fi2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
