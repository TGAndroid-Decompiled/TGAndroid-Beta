package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;
public final class pk7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public pk7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                an.h3(new rt6((byte) 25, (kq7) obj2, (ArrayList) obj, tLObject));
                return;
            case 1:
                kq7 kq7Var = (kq7) obj2;
                ds2 ds2Var = (ds2) obj;
                if (tL_error == null) {
                    kq7Var.f4((TLRPC.Updates) tLObject, false);
                    if (ds2Var != null) {
                        an.h3(ds2Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                an.h3(new rn7((rz7) obj2, tLObject, (ee5) obj, (byte) 15));
                return;
            case 3:
                an.h3(new rn7((y08) obj2, tLObject, (u08) obj, (byte) 16));
                return;
            case 4:
                y08 y08Var = (y08) obj2;
                y08Var.getClass();
                an.h3(new rn7(y08Var, tLObject, (j2d) obj, (byte) 17));
                return;
            case 5:
                ((xg8) obj2).a(tL_error, (TLRPC.TL_secureValue) tLObject, (TLRPC.TL_secureValue) obj);
                return;
            case 6:
                an.h3(new m98((nh8) obj2, tL_error, (ovc) obj, (byte) 5));
                return;
            case 7:
                p pVar = (p) obj2;
                TLObject tLObject2 = (TLObject) obj;
                pVar.getClass();
                if (tLObject instanceof TLRPC.TL_payments_validatedRequestedInfo) {
                    an.h3(new y18(pVar, (TLRPC.TL_payments_validatedRequestedInfo) tLObject, (byte) 29));
                    return;
                } else {
                    an.h3(new ti8(pVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 8:
                p pVar2 = (p) obj2;
                yed yedVar = (yed) obj;
                if (tLObject != null) {
                    if (tLObject instanceof hoc) {
                        qhe qheVar = pVar2.g1;
                        if (qheVar != null) {
                            qheVar.a((hoc) tLObject);
                            return;
                        }
                        TLRPC.Updates updates = ((hoc) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = updates.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                x9c x9cVar = updates.updates.get(i);
                                if (x9cVar instanceof edc) {
                                    messageArr[0] = ((edc) x9cVar).message;
                                } else if (x9cVar instanceof bdc) {
                                    messageArr[0] = ((bdc) x9cVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        pVar2.getMessagesController().f4(updates, false);
                        an.h3(new wi8(pVar2, messageArr, (byte) 0));
                        return;
                    } else if (tLObject instanceof ioc) {
                        an.h3(new wi8(pVar2, (ioc) tLObject, (byte) 1));
                        return;
                    } else {
                        return;
                    }
                }
                v42 v42Var = pVar2.i1;
                if (v42Var == null || !((Boolean) v42Var.a(tL_error)).booleanValue()) {
                    an.h3(new m98(pVar2, tL_error, yedVar, (byte) 8));
                    return;
                }
                return;
            case 9:
                an.h3(new qb7((p) obj2, tLObject, tL_error, (zsc) obj, (byte) 17));
                return;
            case 10:
                an8 an8Var = (an8) obj2;
                ptb ptbVar = (ptb) obj;
                if (tLObject instanceof TLRPC.Updates) {
                    kq7.w1(an8Var.x.g2).f4((TLRPC.Updates) tLObject, false);
                }
                an.h3(new tm8(ptbVar, (byte) 0));
                return;
            case 11:
                an.h3(new m98((sz8) obj2, (rz8) obj, tLObject, (byte) 21));
                return;
            case 12:
                g09 g09Var = (g09) obj2;
                g09Var.getClass();
                an.h3(new qb7(g09Var, tL_error, tLObject, (a0d) obj, (byte) 24));
                return;
            case 13:
                an.h3(new qb7((PrivacyControlActivity) obj2, tL_error, tLObject, (boolean[]) obj, (byte) 26));
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                an.h3(new g49(privacySettingsActivity, (lod) obj, (byte) 2));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                an.h3(new qb7((ProfileActivity) obj2, tLObject, (cgc) obj, tL_error, (byte) 29));
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                an.h3(new l69(profileActivity, tLObject, tL_error, (int[]) obj, (byte) 1));
                return;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                an.h3(new qb7(profileActivity2, tL_error, tLObject, (String) obj, (byte) 28));
                return;
            case 18:
                an.h3(new l69((t89) obj2, tLObject, (cgc) obj, tL_error, (byte) 4));
                return;
            case 19:
                an.h3(new m98((uya) obj2, tL_error, (e) obj, (byte) 27));
                return;
            case 20:
                an.h3(new zc9((y8a) obj2, tLObject, (String) obj, (byte) 16));
                return;
            case 21:
                an.h3(new zc9((y8a) obj2, tLObject, (TLRPC.ChatFull) obj, (byte) 17));
                return;
            case 22:
                an.h3(new l69((iba) obj2, tLObject, (ArrayList) obj, tL_error, (byte) 12));
                return;
            case 23:
                wpa wpaVar = (wpa) obj2;
                ts1 ts1Var = (ts1) obj;
                if (tLObject != null) {
                    wpaVar.getMessagesController().f4((TLRPC.Updates) tLObject, false);
                    if (ts1Var != null) {
                        an.h3(ts1Var);
                        return;
                    }
                    return;
                }
                wpaVar.getClass();
                return;
            case 24:
                an.h3(new zc9((hta) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 28));
                return;
            case 25:
                an.h3(new zc9((ita) obj2, tL_error, (TLRPC.TL_authorization) obj, (byte) 29));
                return;
            case 26:
                an.h3(new l69((lta) obj2, tLObject, tL_error, (bd1) obj, (byte) 21));
                return;
            case 27:
                jua juaVar = (jua) obj2;
                juaVar.getClass();
                an.h3(new l69((a38) juaVar, (TLObject) tL_error, (Object) tLObject, (String) obj, (byte) 22));
                return;
            case 28:
                an.h3(new tja((jua) obj2, (TLRPC.TL_attachMenuBot) obj, (byte) 11));
                return;
            default:
                an.h3(new tja((bxa) obj2, tLObject, (Context) obj));
                return;
        }
    }
}
