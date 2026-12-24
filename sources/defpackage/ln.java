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
import org.telegram.tlgen.TLMethod_bots_setBotInfo;
import org.telegram.tlgen.TLMethod_messages_sendScheduledMessages;
import org.telegram.ui.TwoStepVerificationActivity;
public final class ln implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public ln(String str, ArrayList arrayList) {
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
                nn nnVar = (nn) this.b;
                j38.f(nnVar.e).d(new mn(nnVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                cn.g3(new o57((a50) this.b, (ef) this.c, tLObject, (byte) 10));
                return;
            case 2:
                cn.g3(new o57(tLObject, (pq7) this.b, (ela) this.c));
                return;
            case 3:
                pq7 pq7Var = (pq7) this.b;
                je5 je5Var = (je5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    pq7Var.o4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !uwc.z(user) && !uwc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    cn.g3(new a30(je5Var, arrayList, (byte) 14));
                    return;
                }
                return;
            case 4:
                cn.g3(new om7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                cn.g3(new o57((byte) 25, (wv0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                cn.g3(new om7((vv0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                cn.g3(new o57((byte) 26, (boolean[]) this.b, (mw0) this.c, tLObject));
                return;
            case 8:
                cn.g3(new ky0((r71) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                cn.g3(new om7((ob1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                rj1 rj1Var = (rj1) this.b;
                rj1Var.getClass();
                cn.g3(new ky0(rj1Var, tLObject, (ef) this.c, (byte) 17));
                return;
            case 11:
                cn.g3(new ky0((yk1) this.b, tLObject, (k8c) this.c, (byte) 18));
                return;
            case 12:
                cn.g3(new ky0((pm1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                yx1 yx1Var = (yx1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                yx1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    cn.g3(new wo1(yx1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                cn.g3(new ky0((yx1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                return;
            case 15:
                cn.g3(new om7((yx1) this.b, tLObject, tL_error, (et7) this.c, (byte) 29));
                return;
            case 16:
                yx1 yx1Var2 = (yx1) this.b;
                TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages = (TLMethod_messages_sendScheduledMessages) this.c;
                yx1Var2.getClass();
                if (tL_error == null) {
                    yx1Var2.getMessagesController().d4((TLRPC.Updates) tLObject, false);
                    cn.g3(new dl1(yx1Var2, tLMethod_messages_sendScheduledMessages, (byte) 12));
                    return;
                } else if (tL_error.text != null) {
                    cn.g3(new dl1(yx1Var2, tL_error, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 17:
                cn.g3(new jr1((zv1) this.b, tLObject, (fi7) this.c, (byte) 2));
                return;
            case 18:
                cn.g3(new c12((a52) this.b, (p42) this.c, (byte) 8));
                return;
            case 19:
                cn.g3(new c12((a52) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                return;
            case 20:
                jd2 jd2Var = (jd2) this.b;
                TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = (TLMethod_bots_setBotInfo) this.c;
                TLRPC.UserFull userFull = jd2Var.I0;
                if (userFull != null) {
                    userFull.about = tLMethod_bots_setBotInfo.about;
                    jd2Var.getMessagesStorage().p2(jd2Var.I0, false);
                }
                cn.g3(new dd2(jd2Var, (byte) 1));
                return;
            case 21:
                cn.g3(new c12((te2) this.b, (ef[]) this.c, (byte) 29));
                return;
            case 22:
                di2 di2Var = (di2) this.b;
                di2Var.getClass();
                cn.g3(new dr1(di2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (byte) 9));
                return;
            case 23:
                cn.g3(new jr1((aj2) this.b, tLObject, (k8c) this.c, (byte) 19));
                return;
            case 24:
                cn.g3(new ke2((uk2) this.b, (ds7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (dyc) this.c, tLObject, tL_error);
                return;
            case 26:
                j03 j03Var = (j03) this.b;
                t49 t49Var = (t49) this.c;
                if (tL_error == null) {
                    j03Var.d0.clear();
                    j03Var.c0.clear();
                    j03Var.q0 = 0;
                    j03Var.s = false;
                    j03Var.e = false;
                    j03Var.h = false;
                    j03Var.b = false;
                    j03Var.r = false;
                    j03Var.w = "";
                    cn.g3(new ke2(j03Var, t49Var, (byte) 29));
                    return;
                }
                cn.g3(t49Var);
                return;
            case 27:
                j03 j03Var2 = (j03) this.b;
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
                    j03Var2.getMessagesController().d4(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new a03(j03Var2, user3, (byte) 0));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            j03Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                j03.m(0, user3.first_name, user3.last_name);
                                j03Var2.getMessagesStorage().e(user3.phone, "");
                                g03 g03Var = (g03) j03Var2.d0.get(user3.phone);
                                if (g03Var != null && (indexOf = g03Var.g.indexOf(user3.phone)) != -1) {
                                    g03Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    cn.g3(new jr1(j03Var2, updates, user2, (byte) 28));
                    return;
                }
                return;
            case 28:
                j03 j03Var3 = (j03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    cn.g3(new jr1(j03Var3, editor, (Vector) tLObject, (byte) 29));
                    return;
                }
                return;
            default:
                cn.g3(new x33((y24) this.b, tLObject, (fi7) this.c, (byte) 17));
                return;
        }
    }

    public ln(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
