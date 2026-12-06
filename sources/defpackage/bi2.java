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
public final class bi2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public bi2(gi2 gi2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = gi2Var;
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
                gi2 gi2Var = (gi2) this.d;
                gi2Var.getClass();
                ul.e3(new hda(gi2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                nx2 nx2Var = (nx2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    nx2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    gk7 messagesStorage = nx2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new u51(messagesStorage, arrayList, (byte) 20));
                    }
                    Utilities.h.b(new bx2(nx2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            nx2Var.getMessagesStorage().e(user.phone, "");
                            kx2 kx2Var = (kx2) nx2Var.a0.get(user.phone);
                            if (kx2Var != null && (indexOf = kx2Var.g.indexOf(user.phone)) != -1) {
                                kx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    ul.e3(new zg(nx2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                t57 t57Var = (t57) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    qh7.s1(t57Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                ul.e3(new hda(t57Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                ul.e3(new cea((vea) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (gw1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                vea veaVar = (vea) this.d;
                boolean z3 = this.c;
                k97 k97Var = (k97) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && k97Var != null) {
                        k97Var.A2 = true;
                    }
                    veaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new iu1(veaVar, k97Var));
                    return;
                }
                if (eg4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    pf7 pf7Var = new pf7(veaVar, tL_messages_editMessage, k97Var, eVar, z3);
                    if (k97Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = eg4.c(str2);
                            veaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), pf7Var}, k97Var);
                            return;
                        }
                    }
                }
                ul.e3(new b4a(veaVar, k97Var, (byte) 10));
                if (eVar != null) {
                    ul.e3(new dea(veaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                ul.e3(new hda((lfc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public bi2(nx2 nx2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = nx2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public bi2(t57 t57Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = t57Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public bi2(vea veaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, gw1 gw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = veaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = gw1Var;
        this.f = str;
        this.c = z;
    }

    public bi2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
