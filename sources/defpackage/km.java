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
                xw7.f(mmVar.e).d(new lm(mmVar, (ArrayList) this.c, tLObject, (byte) 0));
                return;
            case 1:
                bm.g3(new lz6((p30) this.b, (de) this.c, tLObject, (byte) 10));
                return;
            case 2:
                bm.g3(new lz6(tLObject, (pk7) this.b, (nda) this.c));
                return;
            case 3:
                pk7 pk7Var = (pk7) this.b;
                w85 w85Var = (w85) this.c;
                if (tLObject instanceof TLRPC.TL_contacts_found) {
                    TLRPC.TL_contacts_found tL_contacts_found = (TLRPC.TL_contacts_found) tLObject;
                    pk7Var.m4(tL_contacts_found.users, false);
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < tL_contacts_found.users.size(); i2++) {
                        TLRPC.User user = tL_contacts_found.users.get(i2);
                        if (!user.self && !moc.z(user) && !moc.C(user.id)) {
                            arrayList.add(user);
                        }
                    }
                    bm.g3(new d40(w85Var, arrayList, (byte) 12));
                    return;
                }
                return;
            case 4:
                bm.g3(new og7(tLObject, (ArrayList) this.c, (String) this.b, tL_error, (byte) 12));
                return;
            case 5:
                bm.g3(new lz6((Object) ((fu0) this.b), tLObject, (Object) ((Context) this.c), (byte) 25));
                return;
            case 6:
                bm.g3(new og7((eu0) this.b, tLObject, (String) this.c, tL_error, (byte) 13));
                return;
            case 7:
                bm.g3(new lz6((Object) ((boolean[]) this.b), tLObject, (Object) ((vu0) this.c), (byte) 26));
                return;
            case 8:
                bm.g3(new tw0((x51) this.b, tLObject, (TL_account.TL_businessChatLink) this.c, (byte) 6));
                return;
            case 9:
                bm.g3(new og7((v91) this.b, tL_error, tLObject, (Calendar) this.c, (byte) 19));
                return;
            case 10:
                wh1 wh1Var = (wh1) this.b;
                wh1Var.getClass();
                bm.g3(new tw0(wh1Var, tLObject, (de) this.c, (byte) 17));
                return;
            case 11:
                bm.g3(new tw0((dj1) this.b, tLObject, (o0c) this.c, (byte) 18));
                return;
            case 12:
                bm.g3(new tw0((sk1) this.b, tLObject, (Activity) this.c, (byte) 21));
                return;
            case 13:
                zv1 zv1Var = (zv1) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                zv1Var.getClass();
                if (tLObject instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    if (!messages_messages.messages.isEmpty()) {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset - messages_messages.offset_id_offset;
                    } else {
                        i = ((TLRPC.messages_Messages) tLObject2).offset_id_offset;
                    }
                    bm.g3(new zm1(zv1Var, i, (byte) 5));
                    return;
                }
                return;
            case 14:
                bm.g3(new tw0((zv1) this.b, tLObject, (TLRPC.User) this.c, (byte) 29));
                return;
            case 15:
                bm.g3(new hp1((zv1) this.b, tLObject, tL_error, (en7) this.c, (byte) 0));
                return;
            case 16:
                zv1 zv1Var2 = (zv1) this.b;
                TLMethod_messages_sendScheduledMessages tLMethod_messages_sendScheduledMessages = (TLMethod_messages_sendScheduledMessages) this.c;
                zv1Var2.getClass();
                if (tL_error == null) {
                    zv1Var2.getMessagesController().b4((TLRPC.Updates) tLObject, false);
                    bm.g3(new ek1(zv1Var2, tLMethod_messages_sendScheduledMessages, (byte) 9));
                    return;
                } else if (tL_error.text != null) {
                    bm.g3(new ek1(zv1Var2, tL_error, (byte) 10));
                    return;
                } else {
                    return;
                }
            case 17:
                bm.g3(new op1((cu1) this.b, tLObject, (fc7) this.c, (byte) 2));
                return;
            case 18:
                bm.g3(new dz1((u22) this.b, (j22) this.c, (byte) 6));
                return;
            case 19:
                bm.g3(new dz1((u22) this.b, (TLRPC.TL_attachMenuBot) this.c, (byte) 7));
                return;
            case 20:
                eb2 eb2Var = (eb2) this.b;
                TLMethod_bots_setBotInfo tLMethod_bots_setBotInfo = (TLMethod_bots_setBotInfo) this.c;
                TLRPC.UserFull userFull = eb2Var.F0;
                if (userFull != null) {
                    userFull.about = tLMethod_bots_setBotInfo.about;
                    eb2Var.getMessagesStorage().p2(eb2Var.F0, false);
                }
                bm.g3(new ya2(eb2Var, (byte) 1));
                return;
            case 21:
                bm.g3(new dz1((oc2) this.b, (de[]) this.c, (byte) 27));
                return;
            case 22:
                xf2 xf2Var = (xf2) this.b;
                xf2Var.getClass();
                bm.g3(new hp1(xf2Var, tL_error, tLObject, (TwoStepVerificationActivity) this.c, false, (byte) 9));
                return;
            case 23:
                bm.g3(new op1((tg2) this.b, tLObject, (o0c) this.c, (byte) 19));
                return;
            case 24:
                bm.g3(new jc2((ni2) this.b, (cm7) this.c, (byte) 15));
                return;
            case 25:
                ConnectionsManager.lambda$sendRequestTyped$3((Executor) this.b, (vpc) this.c, tLObject, tL_error);
                return;
            case 26:
                yx2 yx2Var = (yx2) this.b;
                cy8 cy8Var = (cy8) this.c;
                if (tL_error == null) {
                    yx2Var.a0.clear();
                    yx2Var.Z.clear();
                    yx2Var.n0 = 0;
                    yx2Var.s = false;
                    yx2Var.e = false;
                    yx2Var.h = false;
                    yx2Var.b = false;
                    yx2Var.r = false;
                    yx2Var.w = "";
                    bm.g3(new jc2(yx2Var, cy8Var, (byte) 27));
                    return;
                }
                bm.g3(cy8Var);
                return;
            case 27:
                yx2 yx2Var2 = (yx2) this.b;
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
                    yx2Var2.getMessagesController().b4(updates, false);
                    for (int i4 = 0; i4 < updates.users.size(); i4++) {
                        TLRPC.User user3 = updates.users.get(i4);
                        if (user3.id == user2.id) {
                            Utilities.h.b(new jc2(yx2Var2, user3, (byte) 28));
                            TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                            tL_contact.user_id = user3.id;
                            ArrayList arrayList2 = new ArrayList();
                            arrayList2.add(tL_contact);
                            yx2Var2.getMessagesStorage().g1(arrayList2, false);
                            if (!TextUtils.isEmpty(user3.phone)) {
                                yx2.m(0, user3.first_name, user3.last_name);
                                yx2Var2.getMessagesStorage().e(user3.phone, "");
                                vx2 vx2Var = (vx2) yx2Var2.a0.get(user3.phone);
                                if (vx2Var != null && (indexOf = vx2Var.g.indexOf(user3.phone)) != -1) {
                                    vx2Var.h.set(indexOf, 0);
                                }
                            }
                        }
                    }
                    bm.g3(new op1(yx2Var2, updates, user2, (byte) 28));
                    return;
                }
                return;
            case 28:
                yx2 yx2Var3 = (yx2) this.b;
                SharedPreferences.Editor editor = (SharedPreferences.Editor) this.c;
                if (tLObject instanceof Vector) {
                    bm.g3(new op1(yx2Var3, editor, (Vector) tLObject, (byte) 29));
                    return;
                }
                return;
            default:
                bm.g3(new n13((wy3) this.b, tLObject, (fc7) this.c, (byte) 17));
                return;
        }
    }

    public km(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}
