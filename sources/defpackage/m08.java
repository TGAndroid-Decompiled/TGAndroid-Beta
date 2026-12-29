package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class m08 implements Runnable {
    public final ule H;
    public final boolean I;
    public final String J;
    public final hx0 K;
    public final w61 a;
    public final w61 b;
    public final j2d c;
    public final rbc[] d;
    public final e5e e;
    public final String[] f;
    public final tie h;
    public final boolean[] n;
    public final boolean[] r;
    public final int[] s;
    public final boolean[] w;
    public final dz0 x;
    public final String y;

    public m08(w61 w61Var, w61 w61Var2, j2d j2dVar, rbc[] rbcVarArr, e5e e5eVar, String[] strArr, tie tieVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, dz0 dz0Var, String str, ule uleVar, boolean z, String str2, hx0 hx0Var) {
        this.a = w61Var;
        this.b = w61Var2;
        this.c = j2dVar;
        this.d = rbcVarArr;
        this.e = e5eVar;
        this.f = strArr;
        this.h = tieVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = dz0Var;
        this.y = str;
        this.H = uleVar;
        this.I = z;
        this.J = str2;
        this.K = hx0Var;
    }

    @Override
    public final void run() {
        final w61 w61Var = this.a;
        if (!w61Var.U && !this.b.U) {
            final j2d j2dVar = this.c;
            boolean z = j2dVar.request_wallet;
            rbc[] rbcVarArr = this.d;
            if (!z || rbcVarArr[0] != null) {
                boolean z2 = true;
                w61Var.setLoading(true);
                final ?? tLMethod = new TLMethod();
                final e5e e5eVar = this.e;
                if (TLObject.hasFlag(e5eVar.flags, 2)) {
                    tLMethod.flags |= 2;
                    tLMethod.peer = e5eVar.peer;
                    tLMethod.msg_id = e5eVar.msg_id;
                    tLMethod.button_id = e5eVar.button_id;
                }
                if (TLObject.hasFlag(e5eVar.flags, 4)) {
                    tLMethod.flags |= 4;
                    tLMethod.url = e5eVar.url;
                }
                String str = this.f[0];
                if (str != null) {
                    tLMethod.match_code = str;
                }
                tie tieVar = this.h;
                if (tieVar == null || !tieVar.e.h) {
                    z2 = false;
                }
                tLMethod.write_allowed = z2;
                tLMethod.share_phone_number = this.n[0];
                rbc rbcVar = rbcVarArr[0];
                tLMethod.tonconnect_session = rbcVar;
                rbcVarArr[0] = null;
                if (this.r[0]) {
                    if (rbcVar != null) {
                        Arrays.fill(rbcVar.challenge_answer, (byte) 0);
                        return;
                    }
                    return;
                }
                final int[] iArr = this.s;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
                lc lcVar = new lc((byte) 0);
                final boolean[] zArr = this.w;
                final dz0 dz0Var = this.x;
                final String str2 = this.y;
                final ule uleVar = this.H;
                final boolean z3 = this.I;
                final String str3 = this.J;
                final hx0 hx0Var = this.K;
                connectionsManager.sendRequestTyped(tLMethod, lcVar, new nbf() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        CharSequence Q2;
                        g2d g2dVar = (g2d) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        w61.this.setLoading(false);
                        hyd hydVar = tLMethod;
                        rbc rbcVar2 = hydVar.tonconnect_session;
                        if (rbcVar2 != null) {
                            Arrays.fill(rbcVar2.challenge_answer, (byte) 0);
                        }
                        zArr[0] = true;
                        dz0Var.dismiss();
                        if (tL_error != null) {
                            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                                v41 a = n08.a();
                                String M0 = fj6.M0(2131753083, null);
                                String str4 = str2;
                                if (TextUtils.isEmpty(str4)) {
                                    Q2 = fj6.M0(2131753084, null);
                                } else {
                                    Q2 = nm.Q2(yle.u0(yle.pj, uleVar), fj6.a0(null, null, 2131753085, str4));
                                }
                                a.I(2131624012, M0, Q2).j();
                                return;
                            }
                            n08.a().g0(tL_error, false);
                            return;
                        }
                        n08.b(z3, iArr[0], e5eVar, g2dVar, str3, j2dVar, null, hydVar.share_phone_number, hx0Var);
                    }
                });
            }
        }
    }
}
