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
public final class pl implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public pl(String str, ArrayList arrayList) {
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
                rl rlVar = (rl) this.b;
                ep7.f(rlVar.e).d(new ql(rlVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                gl.d3(new ht6((i20) this.b, (hd) this.c, tLObject, (byte) 10));
                return;
            case 2:
                gl.d3(new ht6(tLObject, (ce7) this.b, (c5a) this.c));
                return;
            case 3:
                ce7 ce7Var = (ce7) this.b;
                s45 s45Var = (s45) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ce7Var.j4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !cec.z(user) && !cec.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    gl.d3(new z20(s45Var, arrayList, (byte) 11));
                    return;
                }
                return;
            case 4:
                gl.d3(new va7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                gl.d3(new ht6((byte) 26, (at0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                gl.d3(new va7((zs0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                gl.d3(new ht6((byte) 27, (boolean[]) this.b, (qt0) this.c, tLObject));
                return;
            case 8:
                gl.d3(new tu0((s41) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                return;
            case 9:
                gl.d3(new va7((l81) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                pg1 pg1Var = (pg1) this.b;
                pg1Var.getClass();
                gl.d3(new tu0(pg1Var, tLObject, (hd) this.c, (byte) 18));
                return;
            case 11:
                gl.d3(new tu0((wh1) this.b, tLObject, (oqb) this.c, (byte) 19));
                return;
            case 12:
                gl.d3(new tu0((kj1) this.b, tLObject, (Activity) this.c, (byte) 22));
                return;
            case 13:
                cv1 cv1Var = (cv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                cv1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    gl.d3(new wl1(cv1Var, i, (byte) 4));
                    return;
                }
                return;
            case 14:
                gl.d3(new qn1((cv1) this.b, tLObject, (TLRPC.User) this.c, (byte) 0));
                return;
            case 15:
                gl.d3(new co1((cv1) this.b, tLObject, tL_error, (rg7) this.c, (byte) 0));
                return;
            case 16:
                cv1 cv1Var2 = (cv1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                cv1Var2.getClass();
                if (tL_error == null) {
                    cv1Var2.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new lj1(cv1Var2, tL_messages_sendScheduledMessages, (byte) 11));
                    return;
                } else if (tL_error.text != null) {
                    gl.d3(new lj1(cv1Var2, tL_error, (byte) 12));
                    return;
                } else {
                    return;
                }
            case 17:
                gl.d3(new qn1((ft1) this.b, tLObject, (y57) this.c, (byte) 5));
                return;
            case 18:
                gl.d3(new gy1((s12) this.b, (l12) this.c, (byte) 7));
                return;
            case 19:
                gl.d3(new gy1((s12) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                return;
            case 20:
                m92 m92Var = (m92) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = m92Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    m92Var.getMessagesStorage().l2(m92Var.E0, false);
                }
                gl.d3(new h92(m92Var, (byte) 2));
                return;
            case 21:
                gl.d3(new gy1((ua2) this.b, (hd[]) this.c, (byte) 29));
                return;
            case 22:
                yd2 yd2Var = (yd2) this.b;
                yd2Var.getClass();
                gl.d3(new co1(yd2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                gl.d3(new qn1((ve2) this.b, tLObject, (oqb) this.c, (byte) 22));
                return;
            case 24:
                gl.d3(new la2((mg2) this.b, (vf7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (zec) this.c, tLObject, tL_error);
                return;
            case 26:
                uv2 uv2Var = (uv2) this.b;
                tp8 tp8Var = (tp8) this.c;
                if (tL_error == null) {
                    uv2Var.a0.clear();
                    uv2Var.Z.clear();
                    uv2Var.n0 = 0;
                    uv2Var.s = false;
                    uv2Var.e = false;
                    uv2Var.h = false;
                    uv2Var.b = false;
                    uv2Var.r = false;
                    uv2Var.w = "";
                    gl.d3(new la2(uv2Var, tp8Var, (byte) 29));
                    return;
                }
                gl.d3(tp8Var);
                return;
            case 27:
                uv2 uv2Var2 = (uv2) this.b;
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
                    uv2Var2.getMessagesController().Y3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.c(new kv2(uv2Var2, user3, (byte) 0));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            uv2Var2.getMessagesStorage().d1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                uv2.m(0, user3.first_name, user3.last_name);
                                uv2Var2.getMessagesStorage().e(user3.phone, "");
                                rv2 rv2Var = (rv2) uv2Var2.a0.get(user3.phone);
                                if (rv2Var != null && (indexOf = rv2Var.g.indexOf(user3.phone)) != -1) {
                                    rv2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    gl.d3(new lv2(uv2Var2, updates, user2, (byte) 0));
                    return;
                }
                return;
            case 28:
                uv2 uv2Var3 = (uv2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    gl.d3(new lv2(uv2Var3, editor, (Vector) tLObject, (byte) 1));
                    return;
                }
                return;
            default:
                gl.d3(new lv2((cw3) this.b, tLObject, (y57) this.c, (byte) 19));
                return;
        }
    }

    public pl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
