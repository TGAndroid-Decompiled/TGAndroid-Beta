package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class sh4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final xa7 d;
    public final String e;
    public boolean f;
    public boolean g;

    public sh4(int i, xa7 xa7Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = xa7Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? og4.t(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = mq1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            og4.I(i);
            z = og4.L(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && og4.I(i).V(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
