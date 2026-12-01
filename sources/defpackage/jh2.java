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
public final class jh2 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final boolean c;
    public final Object d;
    public final Object e;
    public final Object f;

    public jh2(oh2 oh2Var, int[] iArr, ArrayList arrayList, boolean z, TLRPC.User user) {
        this.a = (byte) 0;
        this.d = oh2Var;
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
                oh2 oh2Var = (oh2) this.d;
                oh2Var.getClass();
                gl.d3(new vaa(oh2Var, tL_error, tLObject, (int[]) this.e, (ArrayList) this.b, this.c, (TLRPC.User) this.f));
                return;
            case 1:
                pw2 pw2Var = (pw2) this.d;
                ArrayList arrayList = (ArrayList) this.b;
                ArrayList arrayList2 = (ArrayList) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                if (tL_error == null) {
                    pw2Var.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    ui7 messagesStorage = pw2Var.getMessagesStorage();
                    messagesStorage.getClass();
                    if (!arrayList.isEmpty()) {
                        messagesStorage.a.c(new c51(messagesStorage, arrayList, (byte) 18));
                    }
                    Utilities.h.c(new dw2(pw2Var, arrayList2, (byte) 1));
                    for (int i = 0; i < arrayList2.size(); i++) {
                        TLRPC.User user = (TLRPC.User) arrayList2.get(i);
                        if (!TextUtils.isEmpty(user.phone)) {
                            pw2Var.getMessagesStorage().e(user.phone, "");
                            mw2 mw2Var = (mw2) pw2Var.a0.get(user.phone);
                            if (mw2Var != null && (indexOf = mw2Var.g.indexOf(user.phone)) != -1) {
                                mw2Var.h.set(indexOf, 1);
                            }
                        }
                    }
                    gl.d3(new kg(pw2Var, arrayList2, z, str, (byte) 14));
                    return;
                }
                return;
            case 2:
                i47 i47Var = (i47) this.d;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (TLRPC.TL_chatInviteImporter) this.e;
                boolean z2 = this.c;
                TLRPC.User user2 = (TLRPC.User) this.f;
                TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest = (TLRPC.TL_messages_hideChatJoinRequest) this.b;
                if (tL_error == null) {
                    fg7.s1(i47Var.k).Y3((TLRPC.TL_updates) tLObject, false);
                }
                gl.d3(new vaa(i47Var, tL_error, tLObject, tL_chatInviteImporter, z2, user2, tL_messages_hideChatJoinRequest));
                return;
            case 3:
                gl.d3(new qba((kca) this.d, tLObject, (TLRPC.TL_messages_requestUrlAuth) this.e, (ov1) this.b, (String) this.f, this.c, (byte) 0));
                return;
            case 4:
                kca kcaVar = (kca) this.d;
                boolean z3 = this.c;
                z77 z77Var = (z77) this.e;
                TLRPC.TL_messages_editMessage tL_messages_editMessage = (TLRPC.TL_messages_editMessage) this.b;
                e eVar = (e) this.f;
                if (tL_error == null) {
                    if (z3 && z77Var != null) {
                        z77Var.A2 = true;
                    }
                    kcaVar.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new qt1(kcaVar, z77Var));
                    return;
                }
                if (ue4.r(tL_error.text)) {
                    String str2 = tL_error.text;
                    ge7 ge7Var = new ge7(kcaVar, tL_messages_editMessage, z77Var, eVar, z3);
                    if (z77Var != null && (tL_inputRichMessage = tL_messages_editMessage.rich_message) != null) {
                        ArrayList arrayList3 = new ArrayList(tL_inputRichMessage.documents.size() + tL_inputRichMessage.photos.size());
                        arrayList3.addAll(tL_inputRichMessage.photos);
                        arrayList3.addAll(tL_inputRichMessage.documents);
                        if (!arrayList3.isEmpty()) {
                            int c = ue4.c(str2);
                            kcaVar.getFileRefController().u(new Object[]{arrayList3.get((c < 0 || c >= arrayList3.size()) ? 0 : 0), ge7Var}, z77Var);
                            return;
                        }
                    }
                }
                gl.d3(new fq9(kcaVar, z77Var, (byte) 29));
                if (eVar != null) {
                    gl.d3(new rba(kcaVar, tL_error, eVar, tL_messages_editMessage, (byte) 0));
                    return;
                }
                return;
            default:
                gl.d3(new vaa((pcc) this.d, tL_error, this.c, tLObject, (byte[]) this.e, (String) this.b, (TL_account.passwordInputSettings) this.f));
                return;
        }
    }

    public jh2(pw2 pw2Var, ArrayList arrayList, ArrayList arrayList2, boolean z, String str) {
        this.a = (byte) 1;
        this.d = pw2Var;
        this.b = arrayList;
        this.e = arrayList2;
        this.c = z;
        this.f = str;
    }

    public jh2(i47 i47Var, TLRPC.TL_chatInviteImporter tL_chatInviteImporter, boolean z, TLRPC.User user, TLRPC.TL_messages_hideChatJoinRequest tL_messages_hideChatJoinRequest) {
        this.a = (byte) 2;
        this.d = i47Var;
        this.e = tL_chatInviteImporter;
        this.c = z;
        this.f = user;
        this.b = tL_messages_hideChatJoinRequest;
    }

    public jh2(kca kcaVar, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, ov1 ov1Var, String str, boolean z) {
        this.a = (byte) 3;
        this.d = kcaVar;
        this.e = tL_messages_requestUrlAuth;
        this.b = ov1Var;
        this.f = str;
        this.c = z;
    }

    public jh2(Object obj, boolean z, Object obj2, Object obj3, Object obj4, byte b) {
        this.a = b;
        this.d = obj;
        this.c = z;
        this.e = obj2;
        this.b = obj3;
        this.f = obj4;
    }
}
