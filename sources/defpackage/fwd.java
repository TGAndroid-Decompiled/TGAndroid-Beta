package defpackage;

import android.content.Context;
public final class fwd implements z3e, nz3, kv2, c6g {
    @Override
    public final int a(Context context, String str, boolean z) {
        return pz3.d(context, str, z);
    }

    @Override
    public final int b(Context context, String str) {
        return pz3.a(context, str);
    }

    @Override
    public final byte[] c(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final Object w(pq2 pq2Var) {
        return new nq9(pq2Var.c(jxe.class));
    }
}
