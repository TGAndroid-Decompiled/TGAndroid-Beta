package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class rf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final t87 d;
    public final String e;
    public boolean f;
    public boolean g;

    public rf4(int i, t87 t87Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = t87Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? qe4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = cq1.t(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            qe4.H(i);
            z = qe4.J(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && qe4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
