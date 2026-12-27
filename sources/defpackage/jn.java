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
import org.telegram.ui.TwoStepVerificationActivity;
public final class jn implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public jn(String str, ArrayList arrayList) {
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
                ln lnVar = (ln) this.b;
                e38.f(lnVar.e).d(new kn(lnVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                an.h3(new h57((y40) this.b, (df) this.c, tLObject, (byte) 10));
                return;
            case 2:
                an.h3(new h57(tLObject, (kq7) this.b, (wka) this.c));
                return;
            case 3:
                kq7 kq7Var = (kq7) this.b;
                ee5 ee5Var = (ee5) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    kq7Var.q4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !zfe.z(user) && !zfe.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    an.h3(new y20(ee5Var, arrayList, (byte) 14));
                    return;
                }
                return;
            case 4:
                an.h3(new dm7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                an.h3(new h57((byte) 25, (rv0) this.b, (Context) this.c, tLObject));
                return;
            case 6:
                an.h3(new dm7((qv0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                an.h3(new h57((byte) 26, (boolean[]) this.b, (hw0) this.c, tLObject));
                return;
            case 8:
                an.h3(new fy0((l71) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                an.h3(new dm7((ib1) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                lj1 lj1Var = (lj1) this.b;
                lj1Var.getClass();
                an.h3(new fy0(lj1Var, tLObject, (df) this.c, (byte) 16));
                return;
            case 11:
                an.h3(new fy0((sk1) this.b, tLObject, (nrd) this.c, (byte) 18));
                return;
            case 12:
                an.h3(new fy0((jm1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                rx1 rx1Var = (rx1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                rx1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    an.h3(new qo1(rx1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                an.h3(new fy0((rx1) this.b, tLObject, (TLRPC.User) this.c, (byte) 27));
                return;
            case 15:
                an.h3(new dm7((rx1) this.b, tLObject, tL_error, (at7) this.c, (byte) 29));
                return;
            case 16:
                rx1 rx1Var2 = (rx1) this.b;
                ebd ebdVar = (ebd) this.c;
                rx1Var2.getClass();
                if (tL_error == null) {
                    rx1Var2.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    an.h3(new xk1(rx1Var2, ebdVar, (byte) 12));
                    return;
                } else if (tL_error.text != null) {
                    an.h3(new xk1(rx1Var2, tL_error, (byte) 13));
                    return;
                } else {
                    return;
                }
            case 17:
                an.h3(new dr1((sv1) this.b, tLObject, (vh7) this.c, (byte) 2));
                return;
            case 18:
                an.h3(new v02((t42) this.b, (i42) this.c, (byte) 8));
                return;
            case 19:
                an.h3(new v02((t42) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 9));
                return;
            case 20:
                cd2 cd2Var = (cd2) this.b;
                sxc sxcVar = (sxc) this.c;
                TLRPC.UserFull userFull = cd2Var.I0;
                if (userFull != null) {
                    userFull.about = sxcVar.about;
                    cd2Var.getMessagesStorage().q2(cd2Var.I0, false);
                }
                an.h3(new vc2(cd2Var, (byte) 1));
                return;
            case 21:
                an.h3(new v02((le2) this.b, (df[]) this.c, (byte) 29));
                return;
            case 22:
                uh2 uh2Var = (uh2) this.b;
                uh2Var.getClass();
                an.h3(new xq1(uh2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, (byte) 9));
                return;
            case 23:
                an.h3(new dr1((ri2) this.b, tLObject, (nrd) this.c, (byte) 19));
                return;
            case 24:
                an.h3(new ce2((lk2) this.b, (xr7) this.c, (byte) 17));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$2((Executor) this.b, (jhe) this.c, tLObject, tL_error);
                return;
            case 26:
                b03 b03Var = (b03) this.b;
                o49 o49Var = (o49) this.c;
                if (tL_error == null) {
                    b03Var.d0.clear();
                    b03Var.c0.clear();
                    b03Var.q0 = 0;
                    b03Var.s = false;
                    b03Var.e = false;
                    b03Var.h = false;
                    b03Var.b = false;
                    b03Var.r = false;
                    b03Var.w = "";
                    an.h3(new ce2(b03Var, o49Var, (byte) 29));
                    return;
                }
                an.h3(o49Var);
                return;
            case 27:
                b03 b03Var2 = (b03) this.b;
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
                    b03Var2.getMessagesController().f4(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new sz2(b03Var2, user3, (byte) 0));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            b03Var2.getMessagesStorage().h1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                b03.m(0, user3.first_name, user3.last_name);
                                b03Var2.getMessagesStorage().e(user3.phone, "");
                                yz2 yz2Var = (yz2) b03Var2.d0.get(user3.phone);
                                if (yz2Var != null && (indexOf = yz2Var.g.indexOf(user3.phone)) != -1) {
                                    yz2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    an.h3(new dr1(b03Var2, updates, user2, (byte) 28));
                    return;
                }
                return;
            case 28:
                b03 b03Var3 = (b03) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    an.h3(new dr1(b03Var3, editor, (Vector) tLObject, (byte) 29));
                    return;
                }
                return;
            default:
                an.h3(new p33((t24) this.b, tLObject, (vh7) this.c, (byte) 17));
                return;
        }
    }

    public jn(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
