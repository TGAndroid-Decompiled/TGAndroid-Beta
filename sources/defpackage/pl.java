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
                or7.f(rlVar.e).d(new ql(rlVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                gl.d3(new gv6((s20) this.b, (hd) this.c, tLObject, (byte) 10));
                return;
            case 2:
                gl.d3(new gv6(tLObject, (fg7) this.b, (n7a) this.c));
                return;
            case 3:
                fg7 fg7Var = (fg7) this.b;
                z55 z55Var = (z55) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    fg7Var.j4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !rgc.z(user) && !rgc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    gl.d3(new j30(z55Var, arrayList, (byte) 11));
                    return;
                }
                return;
            case 4:
                gl.d3(new yc7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                gl.d3(new gv6((byte) 26, (mt0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                gl.d3(new yc7((lt0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                gl.d3(new gv6((byte) 27, (boolean[]) this.b, (cu0) this.c, tLObject));
                return;
            case 8:
                gl.d3(new fv0((d51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                return;
            case 9:
                gl.d3(new yc7((x81) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                bh1 bh1Var = (bh1) this.b;
                bh1Var.getClass();
                gl.d3(new fv0(bh1Var, tLObject, (hd) this.c, (byte) 18));
                return;
            case 11:
                gl.d3(new fv0((ii1) this.b, tLObject, (dtb) this.c, (byte) 19));
                return;
            case 12:
                gl.d3(new fv0((wj1) this.b, tLObject, (Activity) this.c, (byte) 22));
                return;
            case 13:
                ov1 ov1Var = (ov1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ov1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    gl.d3(new im1(ov1Var, i, (byte) 4));
                    return;
                }
                return;
            case 14:
                gl.d3(new co1((ov1) this.b, tLObject, (TLRPC.User) this.c, (byte) 0));
                return;
            case 15:
                gl.d3(new po1((ov1) this.b, tLObject, tL_error, (vi7) this.c, (byte) 0));
                return;
            case 16:
                ov1 ov1Var2 = (ov1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                ov1Var2.getClass();
                if (tL_error == null) {
                    ov1Var2.getMessagesController().Y3((TLRPC.Updates) tLObject, false);
                    gl.d3(new xj1(ov1Var2, tL_messages_sendScheduledMessages, (byte) 11));
                    return;
                } else if (tL_error.text != null) {
                    gl.d3(new xj1(ov1Var2, tL_error, (byte) 12));
                    return;
                } else {
                    return;
                }
            case 17:
                gl.d3(new co1((rt1) this.b, tLObject, (z77) this.c, (byte) 5));
                return;
            case 18:
                gl.d3(new sy1((j22) this.b, (y12) this.c, (byte) 7));
                return;
            case 19:
                gl.d3(new sy1((j22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                return;
            case 20:
                ha2 ha2Var = (ha2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ha2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ha2Var.getMessagesStorage().l2(ha2Var.E0, false);
                }
                gl.d3(new ca2(ha2Var, (byte) 2));
                return;
            case 21:
                gl.d3(new sy1((pb2) this.b, (hd[]) this.c, (byte) 28));
                return;
            case 22:
                te2 te2Var = (te2) this.b;
                te2Var.getClass();
                gl.d3(new po1(te2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                gl.d3(new co1((pf2) this.b, tLObject, (dtb) this.c, (byte) 21));
                return;
            case 24:
                gl.d3(new kb2((gh2) this.b, (xh7) this.c, (byte) 16));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (ohc) this.c, tLObject, tL_error);
                return;
            case 26:
                pw2 pw2Var = (pw2) this.b;
                hs8 hs8Var = (hs8) this.c;
                if (tL_error == null) {
                    pw2Var.a0.clear();
                    pw2Var.Z.clear();
                    pw2Var.n0 = 0;
                    pw2Var.s = false;
                    pw2Var.e = false;
                    pw2Var.h = false;
                    pw2Var.b = false;
                    pw2Var.r = false;
                    pw2Var.w = "";
                    gl.d3(new kb2(pw2Var, hs8Var, (byte) 28));
                    return;
                }
                gl.d3(hs8Var);
                return;
            case 27:
                pw2 pw2Var2 = (pw2) this.b;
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
                    pw2Var2.getMessagesController().Y3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.c(new kb2(pw2Var2, user3, (byte) 29));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            pw2Var2.getMessagesStorage().d1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                pw2.m(0, user3.first_name, user3.last_name);
                                pw2Var2.getMessagesStorage().e(user3.phone, "");
                                mw2 mw2Var = (mw2) pw2Var2.a0.get(user3.phone);
                                if (mw2Var != null && (indexOf = mw2Var.g.indexOf(user3.phone)) != -1) {
                                    mw2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    gl.d3(new co1(pw2Var2, updates, user2, (byte) 29));
                    return;
                }
                return;
            case 28:
                pw2 pw2Var3 = (pw2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    gl.d3(new kw2(pw2Var3, editor, (Vector) tLObject, (byte) 0));
                    return;
                }
                return;
            default:
                gl.d3(new kw2((dx3) this.b, tLObject, (z77) this.c, (byte) 18));
                return;
        }
    }

    public pl(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
