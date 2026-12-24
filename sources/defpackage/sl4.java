package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class sl4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final fi7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public sl4(int i, fi7 fi7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = fi7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ok4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = ds1.t(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            ok4.I(i);
            z = ok4.L(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ok4.I(i).V(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
