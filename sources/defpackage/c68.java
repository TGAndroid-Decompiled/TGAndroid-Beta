package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
public final class c68 implements cxc {
    public final int[] a;
    public final d81 b;
    public final d81 c;
    public final TLMethod_messages_requestUrlAuth d;
    public final h01 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final ly0 k;
    public final String l;
    public final z6c m;

    public c68(int[] iArr, d81 d81Var, d81 d81Var2, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, h01 h01Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, ly0 ly0Var, String str2, z6c z6cVar) {
        this.a = iArr;
        this.b = d81Var;
        this.c = d81Var2;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = h01Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = ly0Var;
        this.l = str2;
        this.m = z6cVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        d81 d81Var = this.b;
        d81 d81Var2 = this.c;
        final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.d;
        final h01 h01Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final ly0 ly0Var = this.k;
        final String str2 = this.l;
        final z6c z6cVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !d81Var.U && !d81Var2.U) {
            final ef efVar = new ef(3, null, a.b);
            efVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc((byte) 0), new vwc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence P2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    ef.this.dismiss();
                    h01 h01Var2 = h01Var;
                    if (urlAuthResult2 != null) {
                        h01Var2.dismiss();
                        f68.b(z, num.intValue(), tLMethod_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, ly0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            h01Var2.dismiss();
                            b61 a = f68.a();
                            String M0 = uo6.M0(2131753083, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                P2 = uo6.M0(2131753084, null);
                            } else {
                                P2 = cn.P2(d7c.u0(d7c.pj, z6cVar), uo6.a0(null, null, 2131753085, str3));
                            }
                            a.I(2131624012, M0, P2).j();
                            return;
                        }
                        k09.v(h01Var2.H, h01Var2.K0, tL_error, false);
                    }
                }
            });
        }
    }
}
