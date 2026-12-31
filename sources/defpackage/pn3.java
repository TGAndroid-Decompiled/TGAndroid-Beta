package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class pn3 implements rjf {
    public final byte a = 1;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public pn3(sn3 sn3Var, boolean[] zArr, long j, qn3 qn3Var) {
        this.c = sn3Var;
        this.d = zArr;
        this.b = j;
        this.e = qn3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str;
        byte b = this.a;
        int i = 1;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                qn3 qn3Var = (qn3) obj3;
                zld zldVar = (zld) obj;
                jxb jxbVar = (jxb) obj2;
                ((sn3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (zldVar != null && (tL_textWithEntities = zldVar.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        pm.i3(new jf3(qn3Var, zldVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        qn3Var.f(jxbVar, null);
                        return;
                    }
                }
                return;
            case 1:
                cw6 cw6Var = (cw6) obj4;
                kzb kzbVar = (kzb) obj5;
                kzb kzbVar2 = (kzb) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                jxb jxbVar2 = (jxb) obj2;
                if (jxbVar2 != null) {
                    qe4.d("aicompose.setChatStyle failed: " + jxbVar2.text);
                    cw6Var.l();
                    if (cw6.k((kzb) cw6Var.u1.f(j), kzbVar)) {
                        cw6Var.H1(j, kzbVar2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                zxa zxaVar = (zxa) obj4;
                bf bfVar = (bf) obj5;
                i15 i15Var = (i15) obj3;
                drd drdVar = (drd) obj;
                jxb jxbVar3 = (jxb) obj2;
                if (drdVar == null) {
                    bfVar.dismiss();
                    new j41(i15Var.c, zxaVar.K0).f0(jxbVar3, false);
                    return;
                }
                ew5 ew5Var = new ew5(zxaVar, new boolean[1], bfVar, i15Var, this.b, drdVar);
                jua juaVar = new jua(r1, ew5Var, (byte) 4);
                pm.i3(juaVar, 5000L);
                Runnable[] runnableArr = {c.F(zxaVar.a).l(drdVar, new cd7(juaVar, ew5Var, (byte) 13))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                fd7 fd7Var = (fd7) obj4;
                w9g w9gVar = (w9g) obj3;
                old oldVar = (old) obj;
                jxb jxbVar4 = (jxb) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    pm.r(fd7Var);
                    if (oldVar != null) {
                        w9gVar.b(0, q9g.C(oldVar.result), j);
                        return;
                    }
                    if (jxbVar4 != null) {
                        str = jxbVar4.text;
                    } else {
                        str = "";
                    }
                    if (!"WIDGET_RESPONSE_TIMEOUT".equals(str)) {
                        if (str != null && str.startsWith("FLOOD_WAIT")) {
                            i = 2;
                        } else {
                            i = 3;
                        }
                    }
                    w9gVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public pn3(cw6 cw6Var, long j, kzb kzbVar, kzb kzbVar2) {
        this.c = cw6Var;
        this.b = j;
        this.d = kzbVar;
        this.e = kzbVar2;
    }

    public pn3(zxa zxaVar, bf bfVar, i15 i15Var, long j) {
        this.c = zxaVar;
        this.d = bfVar;
        this.e = i15Var;
        this.b = j;
    }

    public pn3(boolean[] zArr, fd7 fd7Var, w9g w9gVar, long j) {
        this.d = zArr;
        this.c = fd7Var;
        this.e = w9gVar;
        this.b = j;
    }
}
