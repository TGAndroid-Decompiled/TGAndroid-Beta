package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class pf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final z77 d;
    public final String e;
    public boolean f;
    public boolean g;

    public pf4(int i, z77 z77Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = z77Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? le4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = vp1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            le4.I(i);
            z = le4.L(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && le4.I(i).V(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
