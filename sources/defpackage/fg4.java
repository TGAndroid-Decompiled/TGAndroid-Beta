package defpackage;

import android.text.TextUtils;
import org.telegram.tgnet.TLRPC;
public final class fg4 {
    public final int a;
    public final TLRPC.Document b;
    public final String c;
    public final k97 d;
    public final String e;
    public boolean f;
    public boolean g;

    public fg4(int i, k97 k97Var, TLRPC.Document document, String str) {
        this.a = i;
        this.d = k97Var;
        this.b = document;
        this.c = str;
        this.e = TextUtils.isEmpty(str) ? df4.s(null, document) : str;
        a();
    }

    public final void a() {
        boolean z;
        boolean z2 = false;
        String str = this.c;
        if (str != null) {
            z = iq1.u(str);
        } else {
            z = false;
        }
        int i = this.a;
        if (!z) {
            df4.H(i);
            z = df4.K(this.b).exists();
        }
        this.f = z;
        String str2 = this.e;
        if (!TextUtils.isEmpty(str2) && df4.H(i).U(str2)) {
            z2 = true;
        }
        this.g = z2;
    }
}
