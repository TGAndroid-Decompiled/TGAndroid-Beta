package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ok4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final ug7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ok4(int i, ug7 ug7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = ug7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? kj4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = fr1.t(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            kj4.H(i);
            z = kj4.K(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && kj4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
