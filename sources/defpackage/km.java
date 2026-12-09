package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.concurrent.Executor;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.TwoStepVerificationActivity;
public final class km implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public km(String str, ArrayList arrayList) {
        this.a = (byte) 4;
        this.c = arrayList;
        this.b = str;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        int i;
        int indexOf;
        switch (this.a) {
            case 0:
                mm mmVar = (mm) this.b;
                dv7.f(mmVar.e).d(new lm(mmVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                bm.f3(new wx6((q30) this.b, (de) this.c, tLObject, (byte) 10));
                return;
            case 2:
                bm.f3(new wx6(tLObject, (xi7) this.b, (paa) this.c));
                return;
            case 3:
                xi7 xi7Var = (xi7) this.b;
                u75 u75Var = (u75) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    xi7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !bkc.z(user) && !bkc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    bm.f3(new f40(u75Var, arrayList, (byte) 12));
                    return;
                }
                return;
            case 4:
                bm.f3(new nf7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                bm.f3(new wx6((byte) 26, (ju0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                bm.f3(new nf7((iu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                bm.f3(new wx6((byte) 27, (boolean[]) this.b, (zu0) this.c, tLObject));
                return;
            case 8:
                bm.f3(new cw0((a61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                return;
            case 9:
                bm.f3(new nf7((v91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                yh1 yh1Var = (yh1) this.b;
                yh1Var.getClass();
                bm.f3(new cw0(yh1Var, tLObject, (de) this.c, (byte) 18));
                return;
            case 11:
                bm.f3(new cw0((fj1) this.b, tLObject, (mwb) this.c, (byte) 19));
                return;
            case 12:
                bm.f3(new cw0((vk1) this.b, tLObject, (Activity) this.c, (byte) 22));
                return;
            case 13:
                kw1 kw1Var = (kw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                kw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    bm.f3(new hn1(kw1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                bm.f3(new yo1((kw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 2));
                return;
            case 15:
                kw1 kw1Var2 = (kw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                kw1Var2.getClass();
                if (tL_error == null) {
                    kw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new hk1(kw1Var2, tL_messages_sendScheduledMessages, (byte) 12));
                    return;
                } else if (tL_error.text != null) {
                    bm.f3(new hk1(kw1Var2, tL_error, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 16:
                bm.f3(new np1((kw1) this.b, tLObject, tL_error, (ml7) this.c, (byte) 0));
                return;
            case 17:
                bm.f3(new yo1((nu1) this.b, tLObject, (pa7) this.c, (byte) 5));
                return;
            case 18:
                bm.f3(new kz1((f32) this.b, (u22) this.c, (byte) 8));
                return;
            case 19:
                bm.f3(new kz1((f32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                return;
            case 20:
                eb2 eb2Var = (eb2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = eb2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    eb2Var.getMessagesStorage().m2(eb2Var.E0, false);
                }
                bm.f3(new ya2(eb2Var, (byte) 2));
                return;
            case 21:
                bm.f3(new kz1((mc2) this.b, (de[]) this.c, (byte) 29));
                return;
            case 22:
                pf2 pf2Var = (pf2) this.b;
                pf2Var.getClass();
                bm.f3(new np1(pf2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                bm.f3(new yo1((lg2) this.b, tLObject, (mwb) this.c, (byte) 21));
                return;
            case 24:
                bm.f3(new dc2((ci2) this.b, (xh7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (zkc) this.c, tLObject, tL_error);
                return;
            case 26:
                sx2 sx2Var = (sx2) this.b;
                rv8 rv8Var = (rv8) this.c;
                if (tL_error == null) {
                    sx2Var.a0.clear();
                    sx2Var.Z.clear();
                    sx2Var.n0 = 0;
                    sx2Var.s = false;
                    sx2Var.e = false;
                    sx2Var.h = false;
                    sx2Var.b = false;
                    sx2Var.r = false;
                    sx2Var.w = "";
                    bm.f3(new dc2(sx2Var, rv8Var, (byte) 29));
                    return;
                }
                bm.f3(rv8Var);
                return;
            case 27:
                sx2 sx2Var2 = (sx2) this.b;
                TLRPC.User user2 = (TLRPC.User) this.c;
                if (tL_error == null) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    TLRPC.UserProfilePhoto userProfilePhoto = user2.photo;
                    if (userProfilePhoto != null && userProfilePhoto.personal) {
                        for (int i3 = 0; i3 < updates.users.size(); i3++) {
                            if (updates.users.get(i3).id == user2.id) {
                                updates.users.get(i3).photo = user2.photo;
                            }
                        }
                    }
                    sx2Var2.getMessagesController().Z3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new ix2(sx2Var2, user3, (byte) 0));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            sx2Var2.getMessagesStorage().e1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                sx2.m(0, user3.first_name, user3.last_name);
                                sx2Var2.getMessagesStorage().e(user3.phone, "");
                                px2 px2Var = (px2) sx2Var2.a0.get(user3.phone);
                                if (px2Var != null && (indexOf = px2Var.g.indexOf(user3.phone)) != -1) {
                                    px2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    bm.f3(new yo1(sx2Var2, updates, user2, (byte) 29));
                    return;
                }
                return;
            case 28:
                sx2 sx2Var3 = (sx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    bm.f3(new nx2(sx2Var3, editor, (Vector) tLObject, (byte) 0));
                    return;
                }
                return;
            default:
                bm.f3(new nx2((hy3) this.b, tLObject, (pa7) this.c, (byte) 18));
                return;
        }
    }

    public km(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
