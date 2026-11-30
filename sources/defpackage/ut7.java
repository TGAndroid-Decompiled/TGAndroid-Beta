package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class ut7 implements ngc {
    public final int[] a;
    public final d51 b;
    public final d51 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final nx0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final rv0 k;
    public final String l;
    public final trb m;

    public ut7(int[] iArr, d51 d51Var, d51 d51Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, nx0 nx0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, rv0 rv0Var, String str2, trb trbVar) {
        this.a = iArr;
        this.b = d51Var;
        this.c = d51Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = nx0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = rv0Var;
        this.l = str2;
        this.m = trbVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        d51 d51Var = this.b;
        d51 d51Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final nx0 nx0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final rv0 rv0Var = this.k;
        final String str2 = this.l;
        final trb trbVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !d51Var.R && !d51Var2.R) {
            final id idVar = new id(3, null, a.b);
            idVar.q(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new ic((byte) 0), new ggc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence M2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    id.this.dismiss();
                    nx0 nx0Var2 = nx0Var;
                    if (urlAuthResult2 != null) {
                        nx0Var2.dismiss();
                        xt7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, rv0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            nx0Var2.dismiss();
                            e31 a = xt7.a();
                            String M0 = xd6.M0(2131753113, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                M2 = xd6.M0(2131753114, null);
                            } else {
                                M2 = hl.M2(xrb.v0(xrb.xj, trbVar), xd6.a0(null, null, 2131753115, str3));
                            }
                            a.I(2131624012, M0, M2).j();
                            return;
                        }
                        tn8.u(nx0Var2.F, nx0Var2.J0, tL_error, false);
                    }
                }
            });
        }
    }
}
