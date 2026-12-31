package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
public final class ew7 implements yjf {
    public final int[] a;
    public final k61 b;
    public final k61 c;
    public final fee d;
    public final sy0 e;
    public final boolean f;
    public final String g;
    public final o8d h;
    public final String[] i;
    public final boolean j;
    public final ww0 k;
    public final String l;
    public final wue m;

    public ew7(int[] iArr, k61 k61Var, k61 k61Var2, fee feeVar, sy0 sy0Var, boolean z, String str, o8d o8dVar, String[] strArr, boolean z2, ww0 ww0Var, String str2, wue wueVar) {
        this.a = iArr;
        this.b = k61Var;
        this.c = k61Var2;
        this.d = feeVar;
        this.e = sy0Var;
        this.f = z;
        this.g = str;
        this.h = o8dVar;
        this.i = strArr;
        this.j = z2;
        this.k = ww0Var;
        this.l = str2;
        this.m = wueVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        k61 k61Var = this.b;
        k61 k61Var2 = this.c;
        final fee feeVar = this.d;
        final sy0 sy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final o8d o8dVar = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final ww0 ww0Var = this.k;
        final String str2 = this.l;
        final wue wueVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !k61Var.U && !k61Var2.U) {
            final bf bfVar = new bf(3, null, a.b);
            bfVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(feeVar, new mc((byte) 0), new rjf() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence Q2;
                    o8d o8dVar2 = (o8d) obj2;
                    jxb jxbVar = (jxb) obj3;
                    bf.this.dismiss();
                    sy0 sy0Var2 = sy0Var;
                    if (o8dVar2 != null) {
                        sy0Var2.dismiss();
                        gw7.b(z, num.intValue(), feeVar, o8dVar2, str, o8dVar, strArr[0], z2, ww0Var);
                    } else if (jxbVar != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(jxbVar.text)) {
                            sy0Var2.dismiss();
                            j41 a = gw7.a();
                            String M0 = rf6.M0(2131753083, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                Q2 = rf6.M0(2131753084, null);
                            } else {
                                Q2 = pm.Q2(ave.u0(ave.pj, wueVar), rf6.a0(null, null, 2131753085, str3));
                            }
                            a.I(2131624012, M0, Q2).j();
                            return;
                        }
                        qp8.v(sy0Var2.H, sy0Var2.K0, jxbVar, false);
                    }
                }
            });
        }
    }
}
