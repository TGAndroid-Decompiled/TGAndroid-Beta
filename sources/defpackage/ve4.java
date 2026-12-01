package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class ve4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final z77 d;
    public final String e;
    public boolean f;
    public boolean g;

    public ve4(int i, z77 z77Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = z77Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ud4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = pp1.t(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            ud4.H(i);
            z = ud4.J(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ud4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
