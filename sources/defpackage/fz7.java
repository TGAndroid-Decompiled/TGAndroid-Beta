package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class fz7 implements d8f {
    public final int[] a;
    public final v61 b;
    public final v61 c;
    public final h2e d;
    public final dz0 e;
    public final boolean f;
    public final String g;
    public final mzc h;
    public final String[] i;
    public final boolean j;
    public final hx0 k;
    public final String l;
    public final wie m;

    public fz7(int[] iArr, v61 v61Var, v61 v61Var2, h2e h2eVar, dz0 dz0Var, boolean z, String str, mzc mzcVar, String[] strArr, boolean z2, hx0 hx0Var, String str2, wie wieVar) {
        this.a = iArr;
        this.b = v61Var;
        this.c = v61Var2;
        this.d = h2eVar;
        this.e = dz0Var;
        this.f = z;
        this.g = str;
        this.h = mzcVar;
        this.i = strArr;
        this.j = z2;
        this.k = hx0Var;
        this.l = str2;
        this.m = wieVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        v61 v61Var = this.b;
        v61 v61Var2 = this.c;
        final h2e h2eVar = this.d;
        final dz0 dz0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final mzc mzcVar = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final hx0 hx0Var = this.k;
        final String str2 = this.l;
        final wie wieVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !v61Var.U && !v61Var2.U) {
            final ze zeVar = new ze(3, null, a.b);
            zeVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(h2eVar, new lc((byte) 0), new w7f() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence Q2;
                    mzc mzcVar2 = (mzc) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    ze.this.dismiss();
                    dz0 dz0Var2 = dz0Var;
                    if (mzcVar2 != null) {
                        dz0Var2.dismiss();
                        hz7.b(z, num.intValue(), h2eVar, mzcVar2, str, mzcVar, strArr[0], z2, hx0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            dz0Var2.dismiss();
                            u41 a = hz7.a();
                            String M0 = ki6.M0(2131753083, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                Q2 = ki6.M0(2131753084, null);
                            } else {
                                Q2 = nm.Q2(aje.u0(aje.pj, wieVar), ki6.a0(null, null, 2131753085, str3));
                            }
                            a.I(2131624012, M0, Q2).j();
                            return;
                        }
                        vs8.v(dz0Var2.H, dz0Var2.K0, tL_error, false);
                    }
                }
            });
        }
    }
}
