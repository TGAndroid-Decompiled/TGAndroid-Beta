package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ud4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final y57 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ud4(int i, y57 y57Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = y57Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? tc4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = dp1.t(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            tc4.H(i);
            z = tc4.J(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && tc4.H(i).T(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
