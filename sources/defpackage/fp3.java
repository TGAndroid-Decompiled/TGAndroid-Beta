package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class fp3 implements nbf {
    public final byte a = 0;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fp3(ip3 ip3Var, boolean[] zArr, long j, gp3 gp3Var) {
        this.c = ip3Var;
        this.d = zArr;
        this.b = j;
        this.e = gp3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        TLRPC.TL_error tL_error;
        String str;
        byte b = this.a;
        int i = 2;
        long j = this.b;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                gp3 gp3Var = (gp3) obj3;
                sdd sddVar = (sdd) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ((ip3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (sddVar != null && (tL_textWithEntities = sddVar.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        nm.i3(new ah3(gp3Var, sddVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        gp3Var.d(tL_error2, null);
                        return;
                    }
                }
                return;
            case 1:
                zz6 zz6Var = (zz6) obj4;
                h4c h4cVar = (h4c) obj5;
                h4c h4cVar2 = (h4c) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                if (((TLRPC.TL_error) obj2) != null) {
                    ug4.d("aicompose.setChatStyle failed: " + tL_error.text);
                    zz6Var.l();
                    if (zz6.k((h4c) zz6Var.u1.f(j), h4cVar)) {
                        zz6Var.H1(j, h4cVar2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                v4b v4bVar = (v4b) obj4;
                ze zeVar = (ze) obj5;
                a45 a45Var = (a45) obj3;
                lid lidVar = (lid) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (lidVar == null) {
                    zeVar.dismiss();
                    new v41(a45Var.c, v4bVar.K0).g0(tL_error3, false);
                    return;
                }
                pz5 pz5Var = new pz5(v4bVar, new boolean[1], zeVar, a45Var, this.b, lidVar);
                o1b o1bVar = new o1b(r1, pz5Var, (byte) 2);
                nm.i3(o1bVar, 5000L);
                Runnable[] runnableArr = {c.F(v4bVar.a).l(lidVar, new fh7(o1bVar, pz5Var, (byte) 13))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                sh7 sh7Var = (sh7) obj4;
                f2g f2gVar = (f2g) obj3;
                hdd hddVar = (hdd) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nm.r(sh7Var);
                    if (hddVar != null) {
                        f2gVar.b(0, z1g.C(hddVar.result), j);
                        return;
                    }
                    if (tL_error4 != null) {
                        str = tL_error4.text;
                    } else {
                        str = "";
                    }
                    if ("WIDGET_RESPONSE_TIMEOUT".equals(str)) {
                        i = 1;
                    } else if (str == null || !str.startsWith("FLOOD_WAIT")) {
                        i = 3;
                    }
                    f2gVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public fp3(zz6 zz6Var, long j, h4c h4cVar, h4c h4cVar2) {
        this.c = zz6Var;
        this.b = j;
        this.d = h4cVar;
        this.e = h4cVar2;
    }

    public fp3(v4b v4bVar, ze zeVar, a45 a45Var, long j) {
        this.c = v4bVar;
        this.d = zeVar;
        this.e = a45Var;
        this.b = j;
    }

    public fp3(boolean[] zArr, sh7 sh7Var, f2g f2gVar, long j) {
        this.d = zArr;
        this.c = sh7Var;
        this.e = f2gVar;
        this.b = j;
    }
}
