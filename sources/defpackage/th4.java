package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class th4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final dc7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public th4(int i, dc7 dc7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = dc7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? pg4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = oq1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            pg4.I(i);
            z = pg4.L(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && pg4.I(i).V(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
