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
                bm.f3(new zea(wi2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                by2 by2Var = (by2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    by2Var.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    wl7 messagesStorage = by2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.b(new z51(messagesStorage, arrayList, (byte) 20));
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
                g77 g77Var = (g77) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    ij7.s1(g77Var.k).Z3((TLRPC.TL_updates) tLObject, false);
                }
                bm.f3(new zea(g77Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                bm.f3(new ufa((nga) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (gw1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                nga ngaVar = (nga) this.d;
                boolean z3 = this.c;
                xa7 xa7Var = (xa7) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && xa7Var != null) {
                        xa7Var.A2 = true;
                    }
                    ngaVar.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new iu1(ngaVar, xa7Var));
                    return;
                }
                if (vg4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    fh7 fh7Var = new fh7(ngaVar, tL_messages_editMessage, xa7Var, eVar, z3);
                    if (xa7Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = vg4.c(str2);
                            ngaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), fh7Var}, xa7Var);
                            return;
                        }
                    }
                }
                bm.f3(new ty9(ngaVar, xa7Var, (byte) 18));
                if (eVar != null) {
                    bm.f3(new vfa(ngaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new zea((mhc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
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

    public qi2(g77 g77Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = g77Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public qi2(nga ngaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, gw1 gw1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = ngaVar;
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
