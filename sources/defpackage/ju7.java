package defpackage;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.concurrent.Executors;
public final class ju7 implements b23, ev2, nbg, b7e, t50, j81, xe8, pt5, je9, aoe, nk4, w63, z50 {
    public static ju7 H;
    public static final ju7 a = new Object();
    public static final ju7 b = new Object();
    public static final ju7 c = new Object();
    public static final ju7 d = new Object();
    public static final ju7 e = new Object();
    public static final ju7 f = new Object();
    public static final ju7 h = new Object();
    public static final ju7 n = new Object();
    public static final ju7 r = new Object();
    public static final ju7 s = new Object();
    public static final ju7 w = new Object();
    public static final ju7 x = new Object();
    public static final ju7 y = new Object();

    @Override
    public final Object Y0(Uri uri, ic3 ic3Var) {
        return Long.valueOf(ghe.a0(new BufferedReader(new InputStreamReader(ic3Var)).readLine()));
    }

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final String c() {
        return null;
    }

    @Override
    public final xe8 d(lt5 lt5Var, ht5 ht5Var) {
        return new ot5(lt5Var, ht5Var);
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final xe8 g() {
        return new ot5(lt5.o, null);
    }

    @Override
    public final Object mo11get() {
        return new pq5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining(), shortBuffer2.remaining() / 2);
        for (int i3 = 0; i3 < min; i3++) {
            short s2 = shortBuffer.get();
            shortBuffer2.put(s2);
            shortBuffer2.put(s2);
        }
    }

    public final java.lang.Object i(java.io.FileOutputStream r10, defpackage.p13 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ju7.i(java.io.FileOutputStream, p13):java.lang.Object");
    }

    @Override
    public final int k(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return new ez4(true);
    }

    @Override
    public final xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }

    @Override
    public final Object x(jq2 jq2Var) {
        return new etf((i5g) jq2Var.a(i5g.class), (lc4) jq2Var.a(lc4.class));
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
