package defpackage;

import android.text.TextUtils;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class az7 implements cnc {
    public final int[] a;
    public final o61 b;
    public final o61 c;
    public final TLRPC.TL_messages_requestUrlAuth d;
    public final vy0 e;
    public final boolean f;
    public final String g;
    public final TLRPC.UrlAuthResult h;
    public final String[] i;
    public final boolean j;
    public final zw0 k;
    public final String l;
    public final cyb m;

    public az7(int[] iArr, o61 o61Var, o61 o61Var2, TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth, vy0 vy0Var, boolean z, String str, TLRPC.UrlAuthResult urlAuthResult, String[] strArr, boolean z2, zw0 zw0Var, String str2, cyb cybVar) {
        this.a = iArr;
        this.b = o61Var;
        this.c = o61Var2;
        this.d = tL_messages_requestUrlAuth;
        this.e = vy0Var;
        this.f = z;
        this.g = str;
        this.h = urlAuthResult;
        this.i = strArr;
        this.j = z2;
        this.k = zw0Var;
        this.l = str2;
        this.m = cybVar;
    }

    @Override
    public final void a(Object obj) {
        int[] iArr = this.a;
        o61 o61Var = this.b;
        o61 o61Var2 = this.c;
        final TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = this.d;
        final vy0 vy0Var = this.e;
        final boolean z = this.f;
        final String str = this.g;
        final TLRPC.UrlAuthResult urlAuthResult = this.h;
        final String[] strArr = this.i;
        final boolean z2 = this.j;
        final zw0 zw0Var = this.k;
        final String str2 = this.l;
        final cyb cybVar = this.m;
        final Integer num = (Integer) obj;
        if (iArr[0] != num.intValue() && !o61Var.R && !o61Var2.R) {
            final de deVar = new de(3, null, a.b);
            deVar.r(200L);
            ConnectionsManager.getInstance(num.intValue()).sendRequestTyped(tL_messages_requestUrlAuth, new tc((byte) 0), new vmc() {
                @Override
                public final void a(Object obj2, Object obj3) {
                    CharSequence O2;
                    TLRPC.UrlAuthResult urlAuthResult2 = (TLRPC.UrlAuthResult) obj2;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj3;
                    de.this.dismiss();
                    vy0 vy0Var2 = vy0Var;
                    if (urlAuthResult2 != null) {
                        vy0Var2.dismiss();
                        dz7.b(z, num.intValue(), tL_messages_requestUrlAuth, urlAuthResult2, str, urlAuthResult, strArr[0], z2, zw0Var);
                    } else if (tL_error != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(tL_error.text)) {
                            vy0Var2.dismiss();
                            m41 a = dz7.a();
                            String M0 = ki6.M0(2131753115, null);
                            String str3 = str2;
                            if (TextUtils.isEmpty(str3)) {
                                O2 = ki6.M0(2131753116, null);
                            } else {
                                O2 = bm.O2(gyb.u0(gyb.pj, cybVar), ki6.a0(null, null, 2131753117, str3));
                            }
                            a.I(2131624012, M0, O2).j();
                            return;
                        }
                        ft8.v(vy0Var2.E, vy0Var2.H0, tL_error, false);
                    }
                }
            });
        }
    }
}
