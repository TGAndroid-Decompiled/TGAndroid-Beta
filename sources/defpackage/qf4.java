package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class qf4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final s87 d;
    public final String e;
    public boolean f;
    public boolean g;

    public qf4(int i, s87 s87Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = s87Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? pe4.s(null, document) : str;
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
            pe4.H(i);
            z = pe4.J(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && pe4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
