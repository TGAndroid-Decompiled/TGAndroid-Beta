package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class ep3 implements w7f {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public ep3(hp3 hp3Var, boolean[] zArr, long j, fp3 fp3Var) {
        this.c = hp3Var;
        this.d = zArr;
        this.b = j;
        this.e = fp3Var;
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
                fp3 fp3Var = (fp3) obj3;
                yad yadVar = (yad) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((hp3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (yadVar != null && (tL_textWithEntities = yadVar.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        nm.i3(new zg3(fp3Var, yadVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        fp3Var.d(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                sy6 sy6Var = (sy6) obj4;
                q1c q1cVar = (q1c) obj5;
                q1c q1cVar2 = (q1c) obj3;
                TLEnumObject tLEnumObject = (TLEnumObject) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    tg4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    sy6Var.l();
                    if (sy6.k((q1c) sy6Var.u1.f(j), q1cVar)) {
                        sy6Var.H1(j, q1cVar2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                c3b c3bVar = (c3b) obj4;
                ze zeVar = (ze) obj5;
                z35 z35Var = (z35) obj3;
                rfd rfdVar = (rfd) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (rfdVar == null) {
                    zeVar.dismiss();
                    new u41(z35Var.c, c3bVar.K0).g0(tL_error3, false);
                    return;
                }
                nz5 nz5Var = new nz5(c3bVar, new boolean[1], zeVar, z35Var, this.b, rfdVar);
                mda mdaVar = new mda(r1, nz5Var, (byte) 27);
                nm.i3(mdaVar, 5000L);
                Runnable[] runnableArr = {c.F(c3bVar.a).l(rfdVar, new yf7(mdaVar, nz5Var, (byte) 13))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                mg7 mg7Var = (mg7) obj4;
                lyf lyfVar = (lyf) obj3;
                nad nadVar = (nad) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    nm.r(mg7Var);
                    if (nadVar != null) {
                        lyfVar.b(0, fyf.C(nadVar.result), j);
                        return;
                    }
                    if (tL_error4 != null) {
                        str = tL_error4.text;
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
                    lyfVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public ep3(sy6 sy6Var, long j, q1c q1cVar, q1c q1cVar2) {
        this.c = sy6Var;
        this.b = j;
        this.d = q1cVar;
        this.e = q1cVar2;
    }

    public ep3(c3b c3bVar, ze zeVar, z35 z35Var, long j) {
        this.c = c3bVar;
        this.d = zeVar;
        this.e = z35Var;
        this.b = j;
    }

    public ep3(boolean[] zArr, mg7 mg7Var, lyf lyfVar, long j) {
        this.d = zArr;
        this.c = mg7Var;
        this.e = lyfVar;
        this.b = j;
    }
}
