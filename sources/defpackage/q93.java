package defpackage;

import android.content.Context;
import android.net.Uri;
public final class q93 implements il0 {
    public static final vnb d = s8f.a(new t50((byte) 1));
    public final pm7 a;
    public final w27 b;
    public final int c;

    public q93(pd pdVar) {
        this.b = new w27((Context) pdVar.c, (byte) 19);
        pm7 pm7Var = (pm7) d.get();
        pm7Var.getClass();
        this.a = pm7Var;
        this.c = pdVar.b;
    }

    @Override
    public final pd6 F(uy6 uy6Var) {
        byte[] bArr = uy6Var.k;
        if (bArr != null) {
            return O(bArr);
        }
        Uri uri = uy6Var.n;
        if (uri != null) {
            return this.a.a(new p93(this, uri, (byte) 1));
        }
        return null;
    }

    @Override
    public final pd6 O(byte[] bArr) {
        return this.a.a(new p93(this, bArr, (byte) 0));
    }
}
