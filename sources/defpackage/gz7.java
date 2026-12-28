package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
public final class gz7 implements Runnable {
    public final wie H;
    public final boolean I;
    public final String J;
    public final hx0 K;
    public final v61 a;
    public final v61 b;
    public final pzc c;
    public final a9c[] d;
    public final h2e e;
    public final String[] f;
    public final xfe h;
    public final boolean[] n;
    public final boolean[] r;
    public final int[] s;
    public final boolean[] w;
    public final dz0 x;
    public final String y;

    public gz7(v61 v61Var, v61 v61Var2, pzc pzcVar, a9c[] a9cVarArr, h2e h2eVar, String[] strArr, xfe xfeVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, dz0 dz0Var, String str, wie wieVar, boolean z, String str2, hx0 hx0Var) {
        this.a = v61Var;
        this.b = v61Var2;
        this.c = pzcVar;
        this.d = a9cVarArr;
        this.e = h2eVar;
        this.f = strArr;
        this.h = xfeVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = dz0Var;
        this.y = str;
        this.H = wieVar;
        this.I = z;
        this.J = str2;
        this.K = hx0Var;
    }

    @Override
    public final void run() {
        final v61 v61Var = this.a;
        if (!v61Var.U && !this.b.U) {
            final pzc pzcVar = this.c;
            boolean z = pzcVar.request_wallet;
            a9c[] a9cVarArr = this.d;
            if (!z || a9cVarArr[0] != null) {
                boolean z2 = true;
                v61Var.setLoading(true);
                final ?? tLMethod = new TLMethod();
                final h2e h2eVar = this.e;
                if (TLObject.hasFlag(h2eVar.flags, 2)) {
                    tLMethod.flags |= 2;
                    tLMethod.peer = h2eVar.peer;
                    tLMethod.msg_id = h2eVar.msg_id;
                    tLMethod.button_id = h2eVar.button_id;
                }
                if (TLObject.hasFlag(h2eVar.flags, 4)) {
                    tLMethod.flags |= 4;
                    tLMethod.url = h2eVar.url;
                }
                String str = this.f[0];
                if (str != null) {
                    tLMethod.match_code = str;
                }
                xfe xfeVar = this.h;
                if (xfeVar == null || !xfeVar.e.h) {
                    z2 = false;
                }
                tLMethod.write_allowed = z2;
                tLMethod.share_phone_number = this.n[0];
                a9c a9cVar = a9cVarArr[0];
                tLMethod.tonconnect_session = a9cVar;
                a9cVarArr[0] = null;
                if (this.r[0]) {
                    if (a9cVar != null) {
                        Arrays.fill(a9cVar.challenge_answer, (byte) 0);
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
                final wie wieVar = this.H;
                final boolean z3 = this.I;
                final String str3 = this.J;
                final hx0 hx0Var = this.K;
                connectionsManager.sendRequestTyped(tLMethod, lcVar, new w7f() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        CharSequence Q2;
                        mzc mzcVar = (mzc) obj;
                        TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                        v61.this.setLoading(false);
                        mvd mvdVar = tLMethod;
                        a9c a9cVar2 = mvdVar.tonconnect_session;
                        if (a9cVar2 != null) {
                            Arrays.fill(a9cVar2.challenge_answer, (byte) 0);
                        }
                        zArr[0] = true;
                        dz0Var.dismiss();
                        if (tL_error != null) {
                            if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                                u41 a = hz7.a();
                                String M0 = ki6.M0(2131753083, null);
                                String str4 = str2;
                                if (TextUtils.isEmpty(str4)) {
                                    Q2 = ki6.M0(2131753084, null);
                                } else {
                                    Q2 = nm.Q2(aje.u0(aje.pj, wieVar), ki6.a0(null, null, 2131753085, str4));
                                }
                                a.I(2131624012, M0, Q2).j();
                                return;
                            }
                            hz7.a().g0(tL_error, false);
                            return;
                        }
                        hz7.b(z3, iArr[0], h2eVar, mzcVar, str3, pzcVar, null, mvdVar.share_phone_number, hx0Var);
                    }
                });
            }
        }
    }
}
