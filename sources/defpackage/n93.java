package defpackage;

import android.content.Context;
import android.net.Uri;
public final class n93 implements cl0 {
    public static final dnb d = g8f.a(new o50((byte) 1));
    public final wl7 a;
    public final e27 b;
    public final int c;

    public n93(rd rdVar) {
        this.b = new e27((Context) rdVar.c, (byte) 19);
        wl7 wl7Var = (wl7) d.get();
        wl7Var.getClass();
        this.a = wl7Var;
        this.c = rdVar.b;
    }

    @Override
    public final lc6 F(by6 by6Var) {
        byte[] bArr = by6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = by6Var.n;
        if (uri != null) {
            return this.a.a(new m93(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final lc6 O(byte[] bArr) {
        return this.a.a(new m93(this, bArr, (byte) 0));
    }
}
