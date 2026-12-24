package defpackage;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.concurrent.Executors;
public final class nu7 implements j23, mv2, hse, xnc, v50, p81, cf8, yt5, me9, u4d, uk4, e73, b60 {
    public static nu7 H;
    public static final nu7 a = new Object();
    public static final nu7 b = new Object();
    public static final nu7 c = new Object();
    public static final nu7 d = new Object();
    public static final nu7 e = new Object();
    public static final nu7 f = new Object();
    public static final nu7 h = new Object();
    public static final nu7 n = new Object();
    public static final nu7 r = new Object();
    public static final nu7 s = new Object();
    public static final nu7 w = new Object();
    public static final nu7 x = new Object();
    public static final nu7 y = new Object();

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final Object b1(Uri uri, qc3 qc3Var) {
        return Long.valueOf(ayc.a0(new BufferedReader(new InputStreamReader(qc3Var)).readLine()));
    }

    @Override
    public final String c() {
        return null;
    }

    @Override
    public final cf8 d(ut5 ut5Var, qt5 qt5Var) {
        return new xt5(ut5Var, qt5Var);
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final cf8 g() {
        return new xt5(ut5.o, null);
    }

    @Override
    public final Object mo24get() {
        return new yq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final r4d h(Class cls, f73 f73Var) {
        f73Var.getClass();
        return new kz4(true);
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.x13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nu7.i(java.io.FileOutputStream, x13):java.lang.Object");
    }

    @Override
    public final void m(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    @Override
    public final int n(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final r4d t(an2 an2Var, f73 f73Var) {
        return xyb.a(this, an2Var, f73Var);
    }

    @Override
    public final Object w(rq2 rq2Var) {
        return new x9e((cme) rq2Var.a(cme.class), (sc4) rq2Var.a(sc4.class));
    }

    @Override
    public final Object zza() {
        throw new IllegalStateException();
    }

    @Override
    public final void b() {
    }

    @Override
    public final void a(String str) {
    }

    @Override
    public final void f(String str, Throwable th) {
    }
}
