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
public final class lm implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public lm(String str, ArrayList arrayList) {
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
                nm nmVar = (nm) this.b;
                v18.f(nmVar.e).d(new mm(nmVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                cm.f3(new e47((z30) this.b, (ee) this.c, tLObject, (byte) 10));
                return;
            case 2:
                cm.f3(new e47(tLObject, (ep7) this.b, (lja) this.c));
                return;
            case 3:
                ep7 ep7Var = (ep7) this.b;
                cd5 cd5Var = (cd5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    ep7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !muc.z(user) && !muc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    cm.f3(new n40(cd5Var, arrayList, (byte) 13));
                    return;
                }
                return;
            case 4:
                cm.f3(new tl7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                cm.f3(new e47((Object) ((xu0) this.b), tLObject, (Object) ((Context) this.c), (byte) 25));
                return;
            case 6:
                cm.f3(new tl7((wu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                cm.f3(new e47((Object) ((boolean[]) this.b), tLObject, (Object) ((nv0) this.c), (byte) 26));
                return;
            case 8:
                cm.f3(new lx0((r61) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                cm.f3(new tl7((pa1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                ti1 ti1Var = (ti1) this.b;
                ti1Var.getClass();
                cm.f3(new lx0(ti1Var, tLObject, (ee) this.c, (byte) 17));
                return;
            case 11:
                cm.f3(new lx0((ak1) this.b, tLObject, (i6c) this.c, (byte) 18));
                return;
            case 12:
                cm.f3(new lx0((rl1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                zw1 zw1Var = (zw1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                zw1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    cm.f3(new yn1(zw1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                cm.f3(new lx0((zw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                return;
            case 15:
                cm.f3(new tl7((zw1) this.b, tLObject, tL_error, (sr7) this.c, (byte) 29));
                return;
            case 16:
                zw1 zw1Var2 = (zw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                zw1Var2.getClass();
                if (tL_error == null) {
                    zw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    cm.f3(new bl1(zw1Var2, tL_messages_sendScheduledMessages, (byte) 12));
                    return;
                } else if (tL_error.text != null) {
                    cm.f3(new bl1(zw1Var2, tL_error, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 17:
                cm.f3(new hq1((bv1) this.b, tLObject, (ug7) this.c, (byte) 2));
                return;
            case 18:
                cm.f3(new e02((d42) this.b, (s32) this.c, (byte) 7));
                return;
            case 19:
                cm.f3(new e02((d42) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                return;
            case 20:
                ic2 ic2Var = (ic2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = ic2Var.H0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    ic2Var.getMessagesStorage().p2(ic2Var.H0, false);
                }
                cm.f3(new cc2(ic2Var, (byte) 2));
                return;
            case 21:
                cm.f3(new e02((sd2) this.b, (ee[]) this.c, (byte) 28));
                return;
            case 22:
                ah2 ah2Var = (ah2) this.b;
                ah2Var.getClass();
                cm.f3(new eq1(ah2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (byte) 9));
                return;
            case 23:
                cm.f3(new hq1((wh2) this.b, tLObject, (i6c) this.c, (byte) 18));
                return;
            case 24:
                cm.f3(new nd2((qj2) this.b, (do7) this.c, (byte) 16));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (rvc) this.c, tLObject, tL_error);
                return;
            case 26:
                gz2 gz2Var = (gz2) this.b;
                f39 f39Var = (f39) this.c;
                if (tL_error == null) {
                    gz2Var.d0.clear();
                    gz2Var.c0.clear();
                    gz2Var.q0 = 0;
                    gz2Var.s = false;
                    gz2Var.e = false;
                    gz2Var.h = false;
                    gz2Var.b = false;
                    gz2Var.r = false;
                    gz2Var.w = "";
                    cm.f3(new nd2(gz2Var, f39Var, (byte) 28));
                    return;
                }
                cm.f3(f39Var);
                return;
            case 27:
                gz2 gz2Var2 = (gz2) this.b;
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
                    gz2Var2.getMessagesController().Z3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new nd2(gz2Var2, user3, (byte) 29));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            gz2Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                gz2.m(0, user3.first_name, user3.last_name);
                                gz2Var2.getMessagesStorage().e(user3.phone, "");
                                dz2 dz2Var = (dz2) gz2Var2.d0.get(user3.phone);
                                if (dz2Var != null && (indexOf = dz2Var.g.indexOf(user3.phone)) != -1) {
                                    dz2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    cm.f3(new hq1(gz2Var2, updates, user2, (byte) 27));
                    return;
                }
                return;
            case 28:
                gz2 gz2Var3 = (gz2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    cm.f3(new hq1(gz2Var3, editor, (Vector) tLObject, (byte) 28));
                    return;
                }
                return;
            default:
                cm.f3(new l43((q14) this.b, tLObject, (ug7) this.c, (byte) 16));
                return;
        }
    }

    public lm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
