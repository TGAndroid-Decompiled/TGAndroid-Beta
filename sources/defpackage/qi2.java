package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tlgen.TLMethod_messages_editMessage;
import org.telegram.tlgen.TLMethod_messages_hideChatJoinRequest;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
import org.telegram.ui.ActionBar.e;
public final class qi2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qi2(yx2 yx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = yx2Var;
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
                wi2 wi2Var = (wi2) this.d;
                wi2Var.getClass();
                bm.g3(new zga(wi2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                yx2 yx2Var = (yx2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    yx2Var.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    en7 messagesStorage = yx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new w51(messagesStorage, arrayList, (byte) 22));
                    }
                    Utilities.h.b(new ox2(yx2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            yx2Var.getMessagesStorage().e(user.phone, "");
                            vx2 vx2Var = (vx2) yx2Var.a0.get(user.phone);
                            if (vx2Var != null && (indexOf = vx2Var.g.indexOf(user.phone)) != -1) {
                                vx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    bm.g3(new fh(yx2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                p87 p87Var = (p87) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest = (TLMethod_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    pk7.u1(p87Var.k).b4((TLRPC.TL_updates) tLObject, false);
                }
                bm.g3(new zga(p87Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tLMethod_messages_hideChatJoinRequest));
                return;
            case 3:
                bm.g3(new kha((pia) this.d, tLObject, (TLMethod_messages_requestUrlAuth) this.e, (zv1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                pia piaVar = (pia) this.d;
                boolean z3 = this.c;
                fc7 fc7Var = (fc7) this.e;
                TLMethod_messages_editMessage tLMethod_messages_editMessage = (TLMethod_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && fc7Var != null) {
                        fc7Var.B2 = true;
                    }
                    piaVar.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new bu1(piaVar, fc7Var));
                    return;
                }
                if (vg4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    oi7 oi7Var = new oi7(piaVar, tLMethod_messages_editMessage, fc7Var, eVar, z3);
                    if (fc7Var != null && (tL_inputRichMessage = tLMethod_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = vg4.c(str2);
                            piaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), oi7Var}, fc7Var);
                            return;
                        }
                    }
                }
                bm.g3(new ay9(piaVar, fc7Var, (byte) 24));
                if (eVar != null) {
                    bm.g3(new wha(piaVar, tL_error, eVar, tLMethod_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            case 5:
                Utilities.d.b(new zga((swa) this.d, tLObject, (TL_account.inputSimStatus) this.e, (gr9) this.b, tL_error, this.c, (String) this.f));
                return;
            default:
                bm.g3(new zga((lkc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public qi2(p87 p87Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLMethod_messages_hideChatJoinRequest tLMethod_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = p87Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tLMethod_messages_hideChatJoinRequest;
    }

    public qi2(pia piaVar, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, zv1 zv1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = piaVar;
        this.e = tLMethod_messages_requestUrlAuth;
        this.b = zv1Var;
        this.f = str;
        this.c = z;
    }

    public qi2(Object obj, Object obj2, Object obj3, boolean z, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = obj3;
        this.c = z;
        this.f = obj4;
    }

    public qi2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
