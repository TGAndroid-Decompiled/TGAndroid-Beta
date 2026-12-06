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
public final class dm implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public dm(String str, ArrayList arrayList) {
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
                fm fmVar = (fm) this.b;
                yt7.f(fmVar.e).d(new em(fmVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                ul.e3(new rw6((l30) this.b, (wd) this.c, tLObject, (byte) 10));
                return;
            case 2:
                ul.e3(new rw6(tLObject, (qh7) this.b, (u9a) this.c));
                return;
            case 3:
                qh7 qh7Var = (qh7) this.b;
                j75 j75Var = (j75) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    qh7Var.k4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !ijc.z(user) && !ijc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    ul.e3(new c40(j75Var, arrayList, (byte) 11));
                    return;
                }
                return;
            case 4:
                ul.e3(new ie7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                ul.e3(new rw6((Object) ((eu0) this.b), tLObject, (Object) ((Context) this.c), (byte) 26));
                return;
            case 6:
                ul.e3(new ie7((du0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                ul.e3(new rw6((Object) ((boolean[]) this.b), tLObject, (Object) ((uu0) this.c), (byte) 27));
                return;
            case 8:
                ul.e3(new xv0((v51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 7));
                return;
            case 9:
                ul.e3(new ie7((p91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                uh1 uh1Var = (uh1) this.b;
                uh1Var.getClass();
                ul.e3(new xv0(uh1Var, tLObject, (wd) this.c, (byte) 18));
                return;
            case 11:
                ul.e3(new xv0((bj1) this.b, tLObject, (rvb) this.c, (byte) 19));
                return;
            case 12:
                ul.e3(new xv0((pk1) this.b, tLObject, (Activity) this.c, (byte) 22));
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
                    ul.e3(new cn1(gw1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                ul.e3(new to1((gw1) this.b, tLObject, (TLRPC.User) this.c, (byte) 2));
                return;
            case 15:
                gw1 gw1Var2 = (gw1) this.b;
                TLRPC.TL_messages_sendScheduledMessages tL_messages_sendScheduledMessages = (TLRPC.TL_messages_sendScheduledMessages) this.c;
                gw1Var2.getClass();
                if (tL_error == null) {
                    gw1Var2.getMessagesController().Z3((TLRPC.Updates) tLObject, false);
                    ul.e3(new qk1(gw1Var2, tL_messages_sendScheduledMessages, (byte) 11));
                    return;
                } else if (tL_error.text != null) {
                    ul.e3(new qk1(gw1Var2, tL_error, (byte) 12));
                    return;
                } else {
                    return;
                }
            case 16:
                ul.e3(new jp1((gw1) this.b, tLObject, tL_error, (gk7) this.c, (byte) 0));
                return;
            case 17:
                ul.e3(new to1((ju1) this.b, tLObject, (k97) this.c, (byte) 5));
                return;
            case 18:
                ul.e3(new kz1((b32) this.b, (q22) this.c, (byte) 7));
                return;
            case 19:
                ul.e3(new kz1((b32) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 8));
                return;
            case 20:
                za2 za2Var = (za2) this.b;
                TL_bots.setBotInfo setbotinfo = (TL_bots.setBotInfo) this.c;
                TLRPC.UserFull userFull = za2Var.E0;
                if (userFull != null) {
                    userFull.about = setbotinfo.about;
                    za2Var.getMessagesStorage().m2(za2Var.E0, false);
                }
                ul.e3(new ua2(za2Var, (byte) 2));
                return;
            case 21:
                ul.e3(new kz1((hc2) this.b, (wd[]) this.c, (byte) 28));
                return;
            case 22:
                lf2 lf2Var = (lf2) this.b;
                lf2Var.getClass();
                ul.e3(new jp1(lf2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                ul.e3(new to1((hg2) this.b, tLObject, (rvb) this.c, (byte) 21));
                return;
            case 24:
                ul.e3(new cc2((yh2) this.b, (ej7) this.c, (byte) 16));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (fkc) this.c, tLObject, tL_error);
                return;
            case 26:
                nx2 nx2Var = (nx2) this.b;
                mu8 mu8Var = (mu8) this.c;
                if (tL_error == null) {
                    nx2Var.a0.clear();
                    nx2Var.Z.clear();
                    nx2Var.n0 = 0;
                    nx2Var.s = false;
                    nx2Var.e = false;
                    nx2Var.h = false;
                    nx2Var.b = false;
                    nx2Var.r = false;
                    nx2Var.w = "";
                    ul.e3(new cc2(nx2Var, mu8Var, (byte) 28));
                    return;
                }
                ul.e3(mu8Var);
                return;
            case 27:
                nx2 nx2Var2 = (nx2) this.b;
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
                    nx2Var2.getMessagesController().Z3(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new cc2(nx2Var2, user3, (byte) 29));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            nx2Var2.getMessagesStorage().e1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                nx2.m(0, user3.first_name, user3.last_name);
                                nx2Var2.getMessagesStorage().e(user3.phone, "");
                                kx2 kx2Var = (kx2) nx2Var2.a0.get(user3.phone);
                                if (kx2Var != null && (indexOf = kx2Var.g.indexOf(user3.phone)) != -1) {
                                    kx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    ul.e3(new to1(nx2Var2, updates, user2, (byte) 29));
                    return;
                }
                return;
            case 28:
                nx2 nx2Var3 = (nx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    ul.e3(new ix2(nx2Var3, editor, (Vector) tLObject, (byte) 0));
                    return;
                }
                return;
            default:
                ul.e3(new ix2((cy3) this.b, tLObject, (k97) this.c, (byte) 18));
                return;
        }
    }

    public dm(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
