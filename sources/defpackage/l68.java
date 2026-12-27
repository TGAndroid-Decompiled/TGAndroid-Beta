package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class l68 implements qhe {
    public final int[] a;
    public final z71 b;
    public final z71 c;
    public final jad d;
    public final d01 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final hy0 k;
    public final String l;
    public final krd m;

    public l68(int[] iArr, z71 z71Var, z71 z71Var2, jad jadVar, d01 d01Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, hy0 hy0Var, String str2, krd krdVar) {
        this.a = iArr;
        this.b = z71Var;
        this.c = z71Var2;
        this.d = jadVar;
        this.e = d01Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = hy0Var;
        this.l = str2;
        this.m = krdVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        z71 z71Var = this.b;
        z71 z71Var2 = this.c;
        final jad jadVar = this.d;
        final d01 d01Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final hy0 hy0Var = this.k;
        final String str2 = this.l;
        final krd krdVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !z71Var.U && !z71Var2.U) {
            final df dfVar = new df(3, null, a.b);
            dfVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(jadVar, new oc((byte) 0), new jhe() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence Q2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    df.this.dismiss();
                    d01 d01Var2 = d01Var;
                    if (urlAuthResult2 != null) {
                        d01Var2.dismiss();
                        o68.b(z, num.intValue(), jadVar, urlAuthResult2, str, urlAuthResult, strArr[0], z2, hy0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            d01Var2.dismiss();
                            x51 a = o68.a();
                            String M0 = qo6.M0(2131753083, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                Q2 = qo6.M0(2131753084, null);
                            } else {
                                Q2 = an.Q2(ord.u0(ord.pj, krdVar), qo6.a0(null, null, 2131753085, str3));
                            }
                            a.I(2131624012, M0, Q2).j();
                            return;
                        }
                        g19.v(d01Var2.H, d01Var2.K0, tL_error, false);
                    }
                }
            });
        }
    }
}
