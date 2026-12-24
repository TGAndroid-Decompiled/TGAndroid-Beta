package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_requestUrlAuth;
public final class q68 implements kyc {
    public final int[] a;
    public final f81 b;
    public final f81 c;
    public final TLMethod_messages_requestUrlAuth d;
    public final i01 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final my0 k;
    public final String l;
    public final h8c m;

    public q68(int[] iArr, f81 f81Var, f81 f81Var2, TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth, i01 i01Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, my0 my0Var, String str2, h8c h8cVar) {
        this.a = iArr;
        this.b = f81Var;
        this.c = f81Var2;
        this.d = tLMethod_messages_requestUrlAuth;
        this.e = i01Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = my0Var;
        this.l = str2;
        this.m = h8cVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        f81 f81Var = this.b;
        f81 f81Var2 = this.c;
        final TLMethod_messages_requestUrlAuth tLMethod_messages_requestUrlAuth = this.d;
        final i01 i01Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final my0 my0Var = this.k;
        final String str2 = this.l;
        final h8c h8cVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !f81Var.U && !f81Var2.U) {
            final ef efVar = new ef(3, null, a.b);
            efVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tLMethod_messages_requestUrlAuth, new oc((byte) 0), new dyc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence P2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    ef.this.dismiss();
                    i01 i01Var2 = i01Var;
                    if (urlAuthResult2 != null) {
                        i01Var2.dismiss();
                        t68.b(z, num.intValue(), tLMethod_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, my0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            i01Var2.dismiss();
                            d61 a = t68.a();
                            String M0 = xo6.M0(2131753083, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                P2 = xo6.M0(2131753084, null);
                            } else {
                                P2 = cn.P2(l8c.u0(l8c.pj, h8cVar), xo6.a0(null, null, 2131753085, str3));
                            }
                            a.I(2131624012, M0, P2).j();
                            return;
                        }
                        j19.v(i01Var2.H, i01Var2.K0, tL_error, false);
                    }
                }
            });
        }
    }
}
