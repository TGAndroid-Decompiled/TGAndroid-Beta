package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class fx7 implements mkc {
    public final int[] a;
    public final g61 b;
    public final g61 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final qy0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final uw0 k;
    public final String l;
    public final nvb m;

    public fx7(int[] iArr, g61 g61Var, g61 g61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, qy0 qy0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, uw0 uw0Var, String str2, nvb nvbVar) {
        this.a = iArr;
        this.b = g61Var;
        this.c = g61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = qy0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = uw0Var;
        this.l = str2;
        this.m = nvbVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        g61 g61Var = this.b;
        g61 g61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final qy0 qy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final uw0 uw0Var = this.k;
        final String str2 = this.l;
        final nvb nvbVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !g61Var.R && !g61Var2.R) {
            final wd wdVar = new wd(3, null, a.b);
            wdVar.t(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new sc((byte) 0), new fkc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence N2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    wd.this.dismiss();
                    qy0 qy0Var2 = qy0Var;
                    if (urlAuthResult2 != null) {
                        qy0Var2.dismiss();
                        ix7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, uw0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            qy0Var2.dismiss();
                            h41 a = ix7.a();
                            String M0 = fg6.M0(2131753114, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                N2 = fg6.M0(2131753115, null);
                            } else {
                                N2 = ul.N2(svb.w0(svb.vj, nvbVar), fg6.a0(null, null, 2131753116, str3));
                            }
                            a.I(2131624012, M0, N2).j();
                            return;
                        }
                        er8.u(qy0Var2.E, qy0Var2.H0, tL_error, false);
                    }
                }
            });
        }
    }
}
