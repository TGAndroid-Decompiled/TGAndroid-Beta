package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class be4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final s67 d;
    public final String e;
    public boolean f;
    public boolean g;

    public be4(int i, s67 s67Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = s67Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? ad4.r(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = bq1.t(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            ad4.G(i);
            z = ad4.I(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && ad4.G(i).S(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
