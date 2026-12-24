package defpackage;

import android.content.Context;
public final class oxd implements i5e, pz3, mv2, l7g {
    @Override
    public final int a(Context context, String str, boolean z) {
        return rz3.d(context, str, z);
    }

    @Override
    public final int b(Context context, String str) {
        return rz3.a(context, str);
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object w(rq2 rq2Var) {
        return new nr9(rq2Var.c(sye.class));
    }
}
