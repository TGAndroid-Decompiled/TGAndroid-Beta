package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class b58 implements yvc {
    public final int[] a;
    public final f71 b;
    public final f71 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final jz0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final nx0 k;
    public final String l;
    public final f6c m;

    public b58(int[] iArr, f71 f71Var, f71 f71Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, jz0 jz0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, nx0 nx0Var, String str2, f6c f6cVar) {
        this.a = iArr;
        this.b = f71Var;
        this.c = f71Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = jz0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = nx0Var;
        this.l = str2;
        this.m = f6cVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        f71 f71Var = this.b;
        f71 f71Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final jz0 jz0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final nx0 nx0Var = this.k;
        final String str2 = this.l;
        final f6c f6cVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !f71Var.U && !f71Var2.U) {
            final ee eeVar = new ee(3, null, a.b);
            eeVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new rvc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence O2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    ee.this.dismiss();
                    jz0 jz0Var2 = jz0Var;
                    if (urlAuthResult2 != null) {
                        jz0Var2.dismiss();
                        e58.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, nx0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            jz0Var2.dismiss();
                            d51 a = e58.a();
                            String M0 = on6.M0(2131753115, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                O2 = on6.M0(2131753116, null);
                            } else {
                                O2 = cm.O2(j6c.u0(j6c.pj, f6cVar), on6.a0(null, null, 2131753117, str3));
                            }
                            a.I(2131624012, M0, O2).j();
                            return;
                        }
                        wz8.v(jz0Var2.H, jz0Var2.K0, tL_error, false);
                    }
                }
            });
        }
    }
}
