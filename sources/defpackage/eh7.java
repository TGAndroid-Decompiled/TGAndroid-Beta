package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;
public final class eh7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public eh7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                op2 op2Var = (op2) this.c;
                if (tL_error == null) {
                    gj7Var.f4((ezc) tLObject, false);
                    if (op2Var != null) {
                        nm.h3(op2Var);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                nm.h3(new jg7((ls7) this.b, tLObject, (aa5) this.c, (byte) 15));
                return;
            case 2:
                nm.h3(new jg7((st7) this.b, tLObject, (ot7) this.c, (byte) 16));
                return;
            case 3:
                st7 st7Var = (st7) this.b;
                st7Var.getClass();
                nm.h3(new jg7(st7Var, tLObject, (mud) this.c, (byte) 17));
                return;
            case 4:
                ((c98) this.b).a(tL_error, (fnc) tLObject, (fnc) this.c);
                return;
            case 5:
                nm.h3(new o28((q98) this.b, tL_error, (tnd) this.c, (byte) 4));
                return;
            case 6:
                m mVar = (m) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                mVar.getClass();
                if (tLObject instanceof mgd) {
                    nm.h3(new wu7(mVar, (mgd) tLObject, (byte) 26));
                    return;
                } else {
                    nm.h3(new va8(mVar, tL_error, tLObject2, (byte) 1));
                    return;
                }
            case 7:
                m mVar2 = (m) this.b;
                w6e w6eVar = (w6e) this.c;
                if (tLObject != null) {
                    if (tLObject instanceof gfd) {
                        d8f d8fVar = mVar2.g1;
                        if (d8fVar != null) {
                            d8fVar.a((gfd) tLObject);
                            return;
                        }
                        ezc ezcVar = ((gfd) tLObject).updates;
                        TLRPC.Message[] messageArr = new TLRPC.Message[1];
                        int size = ezcVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                zsc zscVar = ezcVar.updates.get(i);
                                if (zscVar instanceof gwc) {
                                    messageArr[0] = ((gwc) zscVar).message;
                                } else if (zscVar instanceof dwc) {
                                    messageArr[0] = ((dwc) zscVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        mVar2.getMessagesController().f4(ezcVar, false);
                        nm.h3(new wu7(mVar2, messageArr, (byte) 27));
                        return;
                    } else if (tLObject instanceof hfd) {
                        nm.h3(new wu7(mVar2, (hfd) tLObject, (byte) 28));
                        return;
                    } else {
                        return;
                    }
                }
                x22 x22Var = mVar2.i1;
                if (x22Var == null || !((Boolean) x22Var.a(tL_error)).booleanValue()) {
                    nm.h3(new o28(mVar2, tL_error, w6eVar, (byte) 7));
                    return;
                }
                return;
            case 8:
                nm.h3(new t47((m) this.b, tLObject, tL_error, (eld) this.c, (byte) 17));
                return;
            case 9:
                we8 we8Var = (we8) this.b;
                cib cibVar = (cib) this.c;
                if (tLObject instanceof ezc) {
                    gj7.w1(we8Var.x.g2).f4((ezc) tLObject, false);
                }
                nm.h3(new pe8(cibVar, (byte) 0));
                return;
            case 10:
                nm.h3(new o28((ir8) this.b, (hr8) this.c, tLObject, (byte) 20));
                return;
            case 11:
                vr8 vr8Var = (vr8) this.b;
                vr8Var.getClass();
                nm.h3(new t47(vr8Var, tL_error, tLObject, (dsd) this.c, (byte) 24));
                return;
            case 12:
                nm.h3(new t47((PrivacyControlActivity) this.b, tL_error, tLObject, (boolean[]) this.c, (byte) 26));
                return;
            case 13:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                privacySettingsActivity.getClass();
                nm.h3(new nd8(privacySettingsActivity, (xfe) this.c, (byte) 29));
                return;
            case 14:
                RectF rectF = ProfileActivity.o7;
                nm.h3(new t47((ProfileActivity) this.b, tLObject, (g1d) this.c, tL_error, (byte) 29));
                return;
            case 15:
                ProfileActivity profileActivity = (ProfileActivity) this.b;
                int[] iArr = (int[]) this.c;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                nm.h3(new xx8(profileActivity, tLObject, tL_error, iArr, (byte) 1));
                return;
            case 16:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                String str = (String) this.c;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                nm.h3(new t47(profileActivity2, tL_error, tLObject, str, (byte) 28));
                return;
            case 17:
                nm.h3(new xx8((a09) this.b, tLObject, (g1d) this.c, tL_error, (byte) 4));
                return;
            case 18:
                nm.h3(new o28((loa) this.b, tL_error, (e) this.c, (byte) 26));
                return;
            case 19:
                nm.h3(new d89((kz9) this.b, tLObject, (String) this.c, (byte) 16));
                return;
            case 20:
                nm.h3(new d89((kz9) this.b, tLObject, (vub) this.c, (byte) 15));
                return;
            case 21:
                nm.h3(new xx8((s1a) this.b, tLObject, (ArrayList) this.c, tL_error, (byte) 12));
                return;
            case 22:
                vfa vfaVar = (vfa) this.b;
                hr1 hr1Var = (hr1) this.c;
                if (tLObject != null) {
                    vfaVar.getMessagesController().f4((ezc) tLObject, false);
                    if (hr1Var != null) {
                        nm.h3(hr1Var);
                        return;
                    }
                    return;
                }
                vfaVar.getClass();
                return;
            case 23:
                nm.h3(new d89((zia) this.b, tL_error, (aqb) this.c, (byte) 27));
                return;
            case 24:
                nm.h3(new d89((aja) this.b, tL_error, (aqb) this.c, (byte) 28));
                return;
            case 25:
                nm.h3(new xx8((cja) this.b, tLObject, tL_error, (tb1) this.c, (byte) 21));
                return;
            case 26:
                zja zjaVar = (zja) this.b;
                zjaVar.getClass();
                nm.h3(new xx8((uv7) zjaVar, (TLObject) tL_error, (Object) tLObject, (String) this.c, (byte) 22));
                return;
            case 27:
                nm.h3(new mda((zja) this.b, (ppb) this.c, (byte) 8));
                return;
            case 28:
                nm.h3(new mda((rma) this.b, tLObject, (Context) this.c));
                return;
            default:
                Utilities.d.b(new xx8((eta) this.b, tLObject, tL_error, (s7c) this.c, (byte) 25));
                return;
        }
    }
}
