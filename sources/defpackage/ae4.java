package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ae4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final a77 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ae4(int i, a77 a77Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = a77Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? zc4.s(null, document) : str;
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
            zc4.H(i);
            z = zc4.J(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && zc4.H(i).T(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
