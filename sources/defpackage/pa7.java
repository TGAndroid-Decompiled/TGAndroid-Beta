package defpackage;

import android.content.Context;
import android.graphics.RectF;
import java.util.ArrayList;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;
public final class pa7 implements RequestDelegate {
    public final byte a;
    public final Object b;
    public final Object c;

    public pa7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                pm.h3(new dk6((gg7) obj2, tLObject, (ArrayList) obj, (byte) 25));
                return;
            case 1:
                gg7 gg7Var = (gg7) obj2;
                bo2 bo2Var = (bo2) obj;
                if (jxbVar == null) {
                    gg7Var.d4((g8d) tLObject, false);
                    if (bo2Var != null) {
                        pm.h3(bo2Var);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                pm.h3(new xc7((kp7) obj2, tLObject, (i75) obj, (byte) 16));
                return;
            case 3:
                pm.h3(new xc7((rq7) obj2, tLObject, (nq7) obj, (byte) 17));
                return;
            case 4:
                rq7 rq7Var = (rq7) obj2;
                rq7Var.getClass();
                pm.h3(new xc7(rq7Var, tLObject, (j6e) obj, (byte) 18));
                return;
            case 5:
                ((h68) obj2).a(jxbVar, (guc) tLObject, (guc) obj);
                return;
            case 6:
                pm.h3(new ky7((t68) obj2, jxbVar, (qzd) obj, (byte) 7));
                return;
            case 7:
                m mVar = (m) obj2;
                TLObject tLObject2 = (TLObject) obj;
                mVar.getClass();
                if (tLObject instanceof asd) {
                    pm.h3(new y78(mVar, (asd) tLObject, (byte) 1));
                    return;
                } else {
                    pm.h3(new x78(mVar, jxbVar, tLObject2, (byte) 1));
                    return;
                }
            case 8:
                m mVar2 = (m) obj2;
                uie uieVar = (uie) obj;
                if (tLObject != null) {
                    if (tLObject instanceof pqd) {
                        yjf yjfVar = mVar2.g1;
                        if (yjfVar != null) {
                            yjfVar.a((pqd) tLObject);
                            return;
                        }
                        g8d g8dVar = ((pqd) tLObject).updates;
                        fac[] facVarArr = new fac[1];
                        int size = g8dVar.updates.size();
                        int i = 0;
                        while (true) {
                            if (i < size) {
                                a2d a2dVar = g8dVar.updates.get(i);
                                if (a2dVar instanceof h5d) {
                                    facVarArr[0] = ((h5d) a2dVar).message;
                                } else if (a2dVar instanceof e5d) {
                                    facVarArr[0] = ((e5d) a2dVar).message;
                                } else {
                                    i++;
                                }
                            }
                        }
                        mVar2.getMessagesController().d4(g8dVar, false);
                        pm.h3(new y78(mVar2, facVarArr, (byte) 2));
                        return;
                    } else if (tLObject instanceof qqd) {
                        pm.h3(new y78(mVar2, (qqd) tLObject, (byte) 3));
                        return;
                    } else {
                        return;
                    }
                }
                u12 u12Var = mVar2.i1;
                if (u12Var == null || !((Boolean) u12Var.a(jxbVar)).booleanValue()) {
                    pm.h3(new ky7(mVar2, jxbVar, uieVar, (byte) 11));
                    return;
                }
                return;
            case 9:
                pm.h3(new h17((m) obj2, tLObject, jxbVar, (bxd) obj, (byte) 17));
                return;
            case 10:
                sb8 sb8Var = (sb8) obj2;
                tcb tcbVar = (tcb) obj;
                if (tLObject instanceof g8d) {
                    gg7.w1(sb8Var.x.g2).d4((g8d) tLObject, false);
                }
                pm.h3(new lb8(tcbVar, (byte) 0));
                return;
            case 11:
                pm.h3(new ky7((do8) obj2, (co8) obj, tLObject, (byte) 23));
                return;
            case 12:
                qo8 qo8Var = (qo8) obj2;
                qo8Var.getClass();
                pm.h3(new h17(qo8Var, jxbVar, tLObject, (a4e) obj, (byte) 25));
                return;
            case 13:
                pm.h3(new h17((PrivacyControlActivity) obj2, jxbVar, tLObject, (boolean[]) obj, (byte) 27));
                return;
            case 14:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.getClass();
                pm.h3(new as8(privacySettingsActivity, (vre) obj, (byte) 3));
                return;
            case 15:
                RectF rectF = ProfileActivity.o7;
                pm.h3(new h17((ProfileActivity) obj2, tLObject, (sad) obj, jxbVar, (byte) 29));
                return;
            case 16:
                ProfileActivity profileActivity = (ProfileActivity) obj2;
                RectF rectF2 = ProfileActivity.o7;
                profileActivity.getClass();
                pm.h3(new pu8(profileActivity, tLObject, jxbVar, (int[]) obj, (byte) 0));
                return;
            case 17:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                RectF rectF3 = ProfileActivity.o7;
                profileActivity2.getClass();
                pm.h3(new pu8((e) profileActivity2, jxbVar, tLObject, (String) obj, (byte) 3));
                return;
            case 18:
                pm.h3(new pu8((Object) ((cm) obj2), tLObject, (Object) ((sad) obj), jxbVar, (byte) 5));
                return;
            case 19:
                pm.h3(new ky7((sja) obj2, jxbVar, (e) obj, (byte) 29));
                return;
            case 20:
                pm.h3(new yy8((ev9) obj2, tLObject, (String) obj, (byte) 18));
                return;
            case 21:
                pm.h3(new yy8((ev9) obj2, tLObject, (lqb) obj, (byte) 17));
                return;
            case 22:
                pm.h3(new pu8((Object) ((px9) obj2), tLObject, (Object) ((ArrayList) obj), jxbVar, (byte) 13));
                return;
            case 23:
                hba hbaVar = (hba) obj2;
                qq1 qq1Var = (qq1) obj;
                if (tLObject != null) {
                    hbaVar.getMessagesController().d4((g8d) tLObject, false);
                    if (qq1Var != null) {
                        pm.h3(qq1Var);
                        return;
                    }
                    return;
                }
                hbaVar.getClass();
                return;
            case 24:
                pm.h3(new yy8((rs1) obj2, jxbVar, (ykb) obj, (byte) 29));
                return;
            case 25:
                pm.h3(new lea((je8) obj2, jxbVar, (ykb) obj, (byte) 0));
                return;
            case 26:
                pm.h3(new pu8((c27) obj2, tLObject, jxbVar, (fb1) obj, (byte) 22));
                return;
            case 27:
                pm.h3(new s2a((jfa) obj2, (mkb) obj, (byte) 13));
                return;
            case 28:
                jfa jfaVar = (jfa) obj2;
                jfaVar.getClass();
                pm.h3(new pu8((e) jfaVar, jxbVar, tLObject, (String) obj, (byte) 23));
                return;
            default:
                pm.h3(new s2a((bia) obj2, tLObject, (Context) obj));
                return;
        }
    }
}
