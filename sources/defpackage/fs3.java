package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Wallet.c;
public final class fs3 implements jhe {
    public final byte a = 2;
    public final long b;
    public final Object c;
    public final Object d;
    public final Object e;

    public fs3(is3 is3Var, boolean[] zArr, long j, gs3 gs3Var) {
        this.c = is3Var;
        this.d = zArr;
        this.b = j;
        this.e = gs3Var;
    }

    @Override
    public final void a(Object obj, Object obj2) {
        TLRPC.TL_textWithEntities tL_textWithEntities;
        String str;
        byte b = this.a;
        long j = this.b;
        int i = 1;
        Object obj3 = this.e;
        Object obj4 = this.c;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj5;
                gs3 gs3Var = (gs3) obj3;
                klc klcVar = (klc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ((is3) obj4).b = -1;
                if (!zArr[0]) {
                    zArr[0] = true;
                    if (klcVar != null && (tL_textWithEntities = klcVar.result_text) != null && !TextUtils.isEmpty(tL_textWithEntities.text)) {
                        an.i3(new uj3(gs3Var, klcVar, (byte) 14), Math.max(0L, 900 - (System.currentTimeMillis() - j)));
                        return;
                    } else {
                        gs3Var.d(tL_error, null);
                        return;
                    }
                }
                return;
            case 1:
                q57 q57Var = (q57) obj4;
                q3c q3cVar = (q3c) obj5;
                q3c q3cVar2 = (q3c) obj3;
                TLRPC.Bool bool = (TLRPC.Bool) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                if (tL_error2 != null) {
                    mk4.d("aicompose.setChatStyle failed: " + tL_error2.text);
                    q57Var.l();
                    if (q57.k((q3c) q57Var.u1.f(j), q3cVar)) {
                        q57Var.H1(j, q3cVar2);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                geb gebVar = (geb) obj4;
                df dfVar = (df) obj5;
                b85 b85Var = (b85) obj3;
                qoc qocVar = (qoc) obj;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) obj2;
                if (qocVar == null) {
                    dfVar.dismiss();
                    new x51(b85Var.c, gebVar.K0).g0(tL_error3, false);
                    return;
                }
                b56 b56Var = new b56(gebVar, new boolean[1], dfVar, b85Var, this.b, qocVar);
                jbb jbbVar = new jbb(r1, b56Var, (byte) 1);
                an.i3(jbbVar, 5000L);
                Runnable[] runnableArr = {c.F(gebVar.a).l(qocVar, new en7(jbbVar, b56Var, (byte) 13))};
                return;
            default:
                boolean[] zArr2 = (boolean[]) obj5;
                un7 un7Var = (un7) obj4;
                b8f b8fVar = (b8f) obj3;
                zkc zkcVar = (zkc) obj;
                TLRPC.TL_error tL_error4 = (TLRPC.TL_error) obj2;
                if (!zArr2[0]) {
                    zArr2[0] = true;
                    an.r(un7Var);
                    if (zkcVar != null) {
                        b8fVar.b(0, v7f.C(zkcVar.result), j);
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
                    b8fVar.b(i, null, j);
                    return;
                }
                return;
        }
    }

    public fs3(q57 q57Var, long j, q3c q3cVar, q3c q3cVar2) {
        this.c = q57Var;
        this.b = j;
        this.d = q3cVar;
        this.e = q3cVar2;
    }

    public fs3(geb gebVar, df dfVar, b85 b85Var, long j) {
        this.c = gebVar;
        this.d = dfVar;
        this.e = b85Var;
        this.b = j;
    }

    public fs3(boolean[] zArr, un7 un7Var, b8f b8fVar, long j) {
        this.d = zArr;
        this.c = un7Var;
        this.e = b8fVar;
        this.b = j;
    }
}
