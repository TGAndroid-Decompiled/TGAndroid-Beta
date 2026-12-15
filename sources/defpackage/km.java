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
                ov7.f(mmVar.e).d(new lm(mmVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                bm.f3(new fy6((p30) this.b, (de) this.c, tLObject, (byte) 10));
                return;
            case 2:
                bm.f3(new fy6(tLObject, (ij7) this.b, (mba) this.c));
                return;
            case 3:
                ij7 ij7Var = (ij7) this.b;
                j85 j85Var = (j85) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ij7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !klc.z(user) && !klc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    bm.f3(new d40(j85Var, arrayList, (byte) 12));
                    return;
                }
                return;
            case 4:
                bm.f3(new yf7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                bm.f3(new fy6((byte) 25, (ju0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                bm.f3(new yf7((iu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                bm.f3(new fy6((byte) 26, (boolean[]) this.b, (zu0) this.c, tLObject));
                return;
            case 8:
                bm.f3(new xw0((a61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                bm.f3(new yf7((y91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                zh1 zh1Var = (zh1) this.b;
                zh1Var.getClass();
                bm.f3(new xw0(zh1Var, tLObject, (de) this.c, (byte) 17));
                return;
            case 11:
                bm.f3(new xw0((gj1) this.b, tLObject, (uxb) this.c, (byte) 18));
                return;
            case 12:
                bm.f3(new xw0((vk1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                gw1 gw1Var = (gw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                gw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    bm.f3(new dn1(gw1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                bm.f3(new xw0((gw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 29));
                return;
            case 15:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                gw1Var2.getClass();
                if (tL_error == null) {
                    gw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    bm.f3(new hk1(gw1Var2, tL_messages_sendScheduledMessages, (byte) 10));
                    return;
                } else if (tL_error.text != null) {
                    bm.f3(new hk1(gw1Var2, tL_error, (byte) 11));
                    return;
                } else {
                    return;
                }
            case 16:
                bm.f3(new kp1((gw1) this.b, tLObject, tL_error, (wl7) this.c, (byte) 0));
                return;
            case 17:
                bm.f3(new ip1((ju1) this.b, tLObject, (xa7) this.c, (byte) 2));
                return;
            case 18:
                bm.f3(new kz1((b32) this.b, (q22) this.c, (byte) 6));
                return;
            case 19:
                bm.f3(new kz1((b32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 7));
                return;
            case 20:
                fb2 fb2Var = (fb2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = fb2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    fb2Var.getMessagesStorage().o2(fb2Var.E0, false);
                }
                bm.f3(new za2(fb2Var, (byte) 2));
                return;
            case 21:
                bm.f3(new kz1((pc2) this.b, (de[]) this.c, (byte) 27));
                return;
            case 22:
                xf2 xf2Var = (xf2) this.b;
                xf2Var.getClass();
                bm.f3(new kp1(xf2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                bm.f3(new ip1((tg2) this.b, tLObject, (uxb) this.c, (byte) 18));
                return;
            case 24:
                bm.f3(new kc2((ni2) this.b, (gi7) this.c, (byte) 15));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (jmc) this.c, tLObject, tL_error);
                return;
            case 26:
                by2 by2Var = (by2) this.b;
                hw8 hw8Var = (hw8) this.c;
                if (tL_error == null) {
                    by2Var.a0.clear();
                    by2Var.Z.clear();
                    by2Var.n0 = 0;
                    by2Var.s = false;
                    by2Var.e = false;
                    by2Var.h = false;
                    by2Var.b = false;
                    by2Var.r = false;
                    by2Var.w = "";
                    bm.f3(new kc2(by2Var, hw8Var, (byte) 27));
                    return;
                }
                bm.f3(hw8Var);
                return;
            case 27:
                by2 by2Var2 = (by2) this.b;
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
                    by2Var2.getMessagesController().Z3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new kc2(by2Var2, user3, (byte) 28));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            by2Var2.getMessagesStorage().f1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                by2.m(0, user3.first_name, user3.last_name);
                                by2Var2.getMessagesStorage().e(user3.phone, "");
                                yx2 yx2Var = (yx2) by2Var2.a0.get(user3.phone);
                                if (yx2Var != null && (indexOf = yx2Var.g.indexOf(user3.phone)) != -1) {
                                    yx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    bm.f3(new ip1(by2Var2, updates, user2, (byte) 27));
                    return;
                }
                return;
            case 28:
                by2 by2Var3 = (by2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    bm.f3(new ip1(by2Var3, editor, (Vector) tLObject, (byte) 28));
                    return;
                }
                return;
            default:
                bm.f3(new g33((sy3) this.b, tLObject, (xa7) this.c, (byte) 16));
                return;
        }
    }

    public km(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
