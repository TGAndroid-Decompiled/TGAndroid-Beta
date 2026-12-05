package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class bg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final e97 d;
    public final String e;
    public boolean f;
    public boolean g;

    public bg4(int i, e97 e97Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = e97Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ze4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = cq1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            ze4.H(i);
            z = ze4.K(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ze4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
