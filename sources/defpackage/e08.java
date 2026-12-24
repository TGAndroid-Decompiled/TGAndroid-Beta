package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
public final class e08 implements cqc {
    public final int[] a;
    public final l61 b;
    public final l61 c;
    public final TLMethod_messages_requestUrlAuth d;
    public final ry0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final vw0 k;
    public final String l;
    public final k0c m;

    public e08(int[] iArr, l61 l61Var, l61 l61Var2, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, ry0 ry0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, vw0 vw0Var, String str2, k0c k0cVar) {
        this.a = iArr;
        this.b = l61Var;
        this.c = l61Var2;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = ry0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = vw0Var;
        this.l = str2;
        this.m = k0cVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        l61 l61Var = this.b;
        l61 l61Var2 = this.c;
        final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.d;
        final ry0 ry0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final vw0 vw0Var = this.k;
        final String str2 = this.l;
        final k0c k0cVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !l61Var.R && !l61Var2.R) {
            final de deVar = new de(3, null, a.b);
            deVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tLMethod_messages_requestUrlAuth, new tc((byte) 0), new vpc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence P2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    de.this.dismiss();
                    ry0 ry0Var2 = ry0Var;
                    if (urlAuthResult2 != null) {
                        ry0Var2.dismiss();
                        h08.b(z, num.intValue(), tLMethod_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, vw0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            ry0Var2.dismiss();
                            j41 a = h08.a();
                            String M0 = wi6.M0(2131753115, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                P2 = wi6.M0(2131753116, null);
                            } else {
                                P2 = bm.P2(p0c.u0(p0c.pj, k0cVar), wi6.a0(null, null, 2131753117, str3));
                            }
                            a.I(2131624012, M0, P2).j();
                            return;
                        }
                        vu8.v(ry0Var2.E, ry0Var2.H0, tL_error, false);
                    }
                }
            });
        }
    }
}
