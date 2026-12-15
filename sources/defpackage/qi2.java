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
public final class qi2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public qi2(wi2 wi2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = wi2Var;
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
                wi2 wi2Var = (wi2) this.d;
                wi2Var.getClass();
                bm.f3(new ffa(wi2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                by2 by2Var = (by2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    by2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm7 messagesStorage = by2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new z51(messagesStorage, arrayList, (byte) 22));
                    }
                    Utilities.h.b(new rx2(by2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            by2Var.getMessagesStorage().e(user.phone, "");
                            yx2 yx2Var = (yx2) by2Var.a0.get(user.phone);
                            if (yx2Var != null && (indexOf = yx2Var.g.indexOf(user.phone)) != -1) {
                                yx2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    bm.f3(new fh(by2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                m77 m77Var = (m77) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    oj7.s1(m77Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                bm.f3(new ffa(m77Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                bm.f3(new aga((tga) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (gw1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                tga tgaVar = (tga) this.d;
                boolean z3 = this.c;
                db7 db7Var = (db7) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && db7Var != null) {
                        db7Var.A2 = true;
                    }
                    tgaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new iu1(tgaVar, db7Var));
                    return;
                }
                if (yg4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    lh7 lh7Var = new lh7(tgaVar, tL_messages_editMessage, db7Var, eVar, z3);
                    if (db7Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = yg4.c(str2);
                            tgaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), lh7Var}, db7Var);
                            return;
                        }
                    }
                }
                bm.f3(new wy9(tgaVar, db7Var, (byte) 19));
                if (eVar != null) {
                    bm.f3(new bga(tgaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new ffa((xhc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public qi2(by2 by2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = by2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public qi2(m77 m77Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = m77Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public qi2(tga tgaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, gw1 gw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = tgaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = gw1Var;
        this.f = str;
        this.c = z;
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
