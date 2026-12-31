package defpackage;

import android.text.TextUtils;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public final class fw7 implements Runnable {
    public final wue H;
    public final boolean I;
    public final String J;
    public final ww0 K;
    public final k61 a;
    public final k61 b;
    public final r8d c;
    public final v7c[] d;
    public final fee e;
    public final String[] f;
    public final vre h;
    public final boolean[] n;
    public final boolean[] r;
    public final int[] s;
    public final boolean[] w;
    public final sy0 x;
    public final String y;

    public fw7(k61 k61Var, k61 k61Var2, r8d r8dVar, v7c[] v7cVarArr, fee feeVar, String[] strArr, vre vreVar, boolean[] zArr, boolean[] zArr2, int[] iArr, boolean[] zArr3, sy0 sy0Var, String str, wue wueVar, boolean z, String str2, ww0 ww0Var) {
        this.a = k61Var;
        this.b = k61Var2;
        this.c = r8dVar;
        this.d = v7cVarArr;
        this.e = feeVar;
        this.f = strArr;
        this.h = vreVar;
        this.n = zArr;
        this.r = zArr2;
        this.s = iArr;
        this.w = zArr3;
        this.x = sy0Var;
        this.y = str;
        this.H = wueVar;
        this.I = z;
        this.J = str2;
        this.K = ww0Var;
    }

    @Override
    public final void run() {
        final k61 k61Var = this.a;
        if (!k61Var.U && !this.b.U) {
            final r8d r8dVar = this.c;
            boolean z = r8dVar.request_wallet;
            v7c[] v7cVarArr = this.d;
            if (!z || v7cVarArr[0] != null) {
                boolean z2 = true;
                k61Var.setLoading(true);
                final ?? tLMethod = new TLMethod();
                final fee feeVar = this.e;
                if (TLObject.hasFlag(feeVar.flags, 2)) {
                    tLMethod.flags |= 2;
                    tLMethod.peer = feeVar.peer;
                    tLMethod.msg_id = feeVar.msg_id;
                    tLMethod.button_id = feeVar.button_id;
                }
                if (TLObject.hasFlag(feeVar.flags, 4)) {
                    tLMethod.flags |= 4;
                    tLMethod.url = feeVar.url;
                }
                String str = this.f[0];
                if (str != null) {
                    tLMethod.match_code = str;
                }
                vre vreVar = this.h;
                if (vreVar == null || !vreVar.e.h) {
                    z2 = false;
                }
                tLMethod.write_allowed = z2;
                tLMethod.share_phone_number = this.n[0];
                v7c v7cVar = v7cVarArr[0];
                tLMethod.tonconnect_session = v7cVar;
                v7cVarArr[0] = null;
                if (this.r[0]) {
                    if (v7cVar != null) {
                        Arrays.fill(v7cVar.challenge_answer, (byte) 0);
                        return;
                    }
                    return;
                }
                final int[] iArr = this.s;
                ConnectionsManager connectionsManager = ConnectionsManager.getInstance(iArr[0]);
                mc mcVar = new mc((byte) 0);
                final boolean[] zArr = this.w;
                final sy0 sy0Var = this.x;
                final String str2 = this.y;
                final wue wueVar = this.H;
                final boolean z3 = this.I;
                final String str3 = this.J;
                final ww0 ww0Var = this.K;
                connectionsManager.sendRequestTyped(tLMethod, mcVar, new rjf() {
                    @Override
                    public final void a(Object obj, Object obj2) {
                        CharSequence Q2;
                        o8d o8dVar = (o8d) obj;
                        jxb jxbVar = (jxb) obj2;
                        k61.this.setLoading(false);
                        i7e i7eVar = tLMethod;
                        v7c v7cVar2 = i7eVar.tonconnect_session;
                        if (v7cVar2 != null) {
                            Arrays.fill(v7cVar2.challenge_answer, (byte) 0);
                        }
                        zArr[0] = true;
                        sy0Var.dismiss();
                        if (jxbVar != null) {
                            if ("URL_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                                j41 a = gw7.a();
                                String M0 = rf6.M0(2131753083, null);
                                String str4 = str2;
                                if (TextUtils.isEmpty(str4)) {
                                    Q2 = rf6.M0(2131753084, null);
                                } else {
                                    Q2 = pm.Q2(ave.u0(ave.pj, wueVar), rf6.a0(null, null, 2131753085, str4));
                                }
                                a.I(2131624012, M0, Q2).j();
                                return;
                            }
                            gw7.a().f0(jxbVar, false);
                            return;
                        }
                        gw7.b(z3, iArr[0], feeVar, o8dVar, str3, r8dVar, null, i7eVar.share_phone_number, ww0Var);
                    }
                });
            }
        }
    }
}
