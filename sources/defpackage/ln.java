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
                v28.f(nnVar.e).d(new mn(nnVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                cn.g3(new z47((a50) this.b, (ef) this.c, tLObject, (byte) 10));
                return;
            case 2:
                cn.g3(new z47(tLObject, (cq7) this.b, (dka) this.c));
                return;
            case 3:
                cq7 cq7Var = (cq7) this.b;
                fe5 fe5Var = (fe5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    cq7Var.p4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !lvc.z(user) && !lvc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    cn.g3(new a30(fe5Var, arrayList, (byte) 14));
                    return;
                }
                return;
            case 4:
                cn.g3(new xl7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                cn.g3(new z47((Object) ((vv0) this.b), tLObject, (Object) ((Context) this.c), (byte) 25));
                return;
            case 6:
                cn.g3(new xl7((uv0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                cn.g3(new z47((Object) ((boolean[]) this.b), tLObject, (Object) ((lw0) this.c), (byte) 26));
                return;
            case 8:
                cn.g3(new jy0((p71) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                cn.g3(new xl7((mb1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                pj1 pj1Var = (pj1) this.b;
                pj1Var.getClass();
                cn.g3(new jy0(pj1Var, tLObject, (ef) this.c, (byte) 17));
                return;
            case 11:
                cn.g3(new jy0((wk1) this.b, tLObject, (c7c) this.c, (byte) 18));
                return;
            case 12:
                cn.g3(new jy0((nm1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                wx1 wx1Var = (wx1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                wx1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    cn.g3(new uo1(wx1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                cn.g3(new jy0((wx1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                return;
            case 15:
                cn.g3(new xl7((wx1) this.b, tLObject, tL_error, (qs7) this.c, (byte) 29));
                return;
            case 16:
                wx1 wx1Var2 = (wx1) this.b;
                TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages = (TLMethod_messages_sendScheduledMessages) this.c;
                wx1Var2.getClass();
                if (tL_error == null) {
                    wx1Var2.getMessagesController().e4((TLRPC.Updates) tLObject, false);
                    cn.g3(new bl1(wx1Var2, tLMethod_messages_sendScheduledMessages, (byte) 12));
                    return;
                } else if (tL_error.text != null) {
                    cn.g3(new bl1(wx1Var2, tL_error, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 17:
                cn.g3(new hr1((xv1) this.b, tLObject, (qh7) this.c, (byte) 2));
                return;
            case 18:
                cn.g3(new a12((y42) this.b, (n42) this.c, (byte) 8));
                return;
            case 19:
                cn.g3(new a12((y42) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                return;
            case 20:
                id2 id2Var = (id2) this.b;
                TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = (TLMethod_bots_setBotInfo) this.c;
                TLRPC.UserFull userFull = id2Var.I0;
                if (userFull != null) {
                    userFull.about = tLMethod_bots_setBotInfo.about;
                    id2Var.getMessagesStorage().p2(id2Var.I0, false);
                }
                cn.g3(new bd2(id2Var, (byte) 1));
                return;
            case 21:
                cn.g3(new a12((se2) this.b, (ef[]) this.c, (byte) 29));
                return;
            case 22:
                bi2 bi2Var = (bi2) this.b;
                bi2Var.getClass();
                cn.g3(new br1(bi2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (byte) 9));
                return;
            case 23:
                cn.g3(new hr1((yi2) this.b, tLObject, (c7c) this.c, (byte) 19));
                return;
            case 24:
                cn.g3(new je2((sk2) this.b, (pr7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (vwc) this.c, tLObject, tL_error);
                return;
            case 26:
                h03 h03Var = (h03) this.b;
                t39 t39Var = (t39) this.c;
                if (tL_error == null) {
                    h03Var.d0.clear();
                    h03Var.c0.clear();
                    h03Var.q0 = 0;
                    h03Var.s = false;
                    h03Var.e = false;
                    h03Var.h = false;
                    h03Var.b = false;
                    h03Var.r = false;
                    h03Var.w = "";
                    cn.g3(new je2(h03Var, t39Var, (byte) 29));
                    return;
                }
                cn.g3(t39Var);
                return;
            case 27:
                h03 h03Var2 = (h03) this.b;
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
                    h03Var2.getMessagesController().e4(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new yz2(h03Var2, user3, (byte) 0));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            h03Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                h03.m(0, user3.first_name, user3.last_name);
                                h03Var2.getMessagesStorage().e(user3.phone, "");
                                e03 e03Var = (e03) h03Var2.d0.get(user3.phone);
                                if (e03Var != null && (indexOf = e03Var.g.indexOf(user3.phone)) != -1) {
                                    e03Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    cn.g3(new hr1(h03Var2, updates, user2, (byte) 28));
                    return;
                }
                return;
            case 28:
                h03 h03Var3 = (h03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    cn.g3(new hr1(h03Var3, editor, (Vector) tLObject, (byte) 29));
                    return;
                }
                return;
            default:
                cn.g3(new v33((w24) this.b, tLObject, (qh7) this.c, (byte) 17));
                return;
        }
    }

    public ln(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
