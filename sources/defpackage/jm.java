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
public final class jm implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public jm(String str, ArrayList arrayList) {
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
                lm lmVar = (lm) this.b;
                ru7.f(lmVar.e).d(new km(lmVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                am.f3(new kx6((p30) this.b, (ce) this.c, tLObject, (byte) 10));
                return;
            case 2:
                am.f3(new kx6(tLObject, (li7) this.b, (haa) this.c));
                return;
            case 3:
                li7 li7Var = (li7) this.b;
                t75 t75Var = (t75) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    li7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !rjc.z(user) && !rjc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    am.f3(new d40(t75Var, arrayList, (byte) 12));
                    return;
                }
                return;
            case 4:
                am.f3(new bf7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                am.f3(new kx6((byte) 25, (ju0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                am.f3(new bf7((iu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                am.f3(new kx6((byte) 26, (boolean[]) this.b, (zu0) this.c, tLObject));
                return;
            case 8:
                am.f3(new xw0((a61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                am.f3(new bf7((v91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                wh1 wh1Var = (wh1) this.b;
                wh1Var.getClass();
                am.f3(new xw0(wh1Var, tLObject, (ce) this.c, (byte) 17));
                return;
            case 11:
                am.f3(new xw0((dj1) this.b, tLObject, (iwb) this.c, (byte) 18));
                return;
            case 12:
                am.f3(new xw0((sk1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                hw1 hw1Var = (hw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                hw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    am.f3(new en1(hw1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                am.f3(new wo1((hw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 1));
                return;
            case 15:
                hw1 hw1Var2 = (hw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                hw1Var2.getClass();
                if (tL_error == null) {
                    hw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    am.f3(new ek1(hw1Var2, tL_messages_sendScheduledMessages, (byte) 12));
                    return;
                } else if (tL_error.text != null) {
                    am.f3(new ek1(hw1Var2, tL_error, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 16:
                am.f3(new lp1((hw1) this.b, tLObject, tL_error, (zk7) this.c, (byte) 0));
                return;
            case 17:
                am.f3(new wo1((ku1) this.b, tLObject, (ca7) this.c, (byte) 4));
                return;
            case 18:
                am.f3(new gz1((b32) this.b, (q22) this.c, (byte) 8));
                return;
            case 19:
                am.f3(new gz1((b32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                return;
            case 20:
                cb2 cb2Var = (cb2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = cb2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    cb2Var.getMessagesStorage().m2(cb2Var.E0, false);
                }
                am.f3(new wa2(cb2Var, (byte) 2));
                return;
            case 21:
                am.f3(new gz1((kc2) this.b, (ce[]) this.c, (byte) 29));
                return;
            case 22:
                of2 of2Var = (of2) this.b;
                of2Var.getClass();
                am.f3(new lp1(of2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                am.f3(new wo1((kg2) this.b, tLObject, (iwb) this.c, (byte) 20));
                return;
            case 24:
                am.f3(new bc2((bi2) this.b, (jh7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (qkc) this.c, tLObject, tL_error);
                return;
            case 26:
                px2 px2Var = (px2) this.b;
                iv8 iv8Var = (iv8) this.c;
                if (tL_error == null) {
                    px2Var.a0.clear();
                    px2Var.Z.clear();
                    px2Var.n0 = 0;
                    px2Var.s = false;
                    px2Var.e = false;
                    px2Var.h = false;
                    px2Var.b = false;
                    px2Var.r = false;
                    px2Var.w = "";
                    am.f3(new bc2(px2Var, iv8Var, (byte) 29));
                    return;
                }
                am.f3(iv8Var);
                return;
            case 27:
                px2 px2Var2 = (px2) this.b;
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
                    px2Var2.getMessagesController().Z3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new gx2(px2Var2, user3, (byte) 0));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            px2Var2.getMessagesStorage().e1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                px2.m(0, user3.first_name, user3.last_name);
                                px2Var2.getMessagesStorage().e(user3.phone, "");
                                mx2 mx2Var = (mx2) px2Var2.a0.get(user3.phone);
                                if (mx2Var != null && (indexOf = mx2Var.g.indexOf(user3.phone)) != -1) {
                                    mx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    am.f3(new wo1(px2Var2, updates, user2, (byte) 28));
                    return;
                }
                return;
            case 28:
                px2 px2Var3 = (px2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    am.f3(new wo1(px2Var3, editor, (Vector) tLObject, (byte) 29));
                    return;
                }
                return;
            default:
                am.f3(new d13((ey3) this.b, tLObject, (ca7) this.c, (byte) 17));
                return;
        }
    }

    public jm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
