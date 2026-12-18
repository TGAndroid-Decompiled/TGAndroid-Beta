package defpackage;

import android.net.Uri;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.nio.ShortBuffer;
import java.util.concurrent.Executors;
public final class bt7 implements h13, ju2, spe, tlc, v40, p71, nd8, rs5, uc9, k2d, qj4, a63, b50 {
    public static bt7 H;
    public static final bt7 a = new Object();
    public static final bt7 b = new Object();
    public static final bt7 c = new Object();
    public static final bt7 d = new Object();
    public static final bt7 e = new Object();
    public static final bt7 f = new Object();
    public static final bt7 h = new Object();
    public static final bt7 n = new Object();
    public static final bt7 r = new Object();
    public static final bt7 s = new Object();
    public static final bt7 w = new Object();
    public static final bt7 x = new Object();
    public static final bt7 y = new Object();

    @Override
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override
    public final Object b1(Uri uri, mb3 mb3Var) {
        return Long.valueOf(ovc.a0(new BufferedReader(new InputStreamReader(mb3Var)).readLine()));
    }

    @Override
    public final String c() {
        return null;
    }

    public final java.lang.Object d(java.io.FileOutputStream r10, defpackage.v03 r11) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bt7.d(java.io.FileOutputStream, v03):java.lang.Object");
    }

    @Override
    public final byte[] e(int i, int i2, byte[] bArr) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    @Override
    public final nd8 g(ns5 ns5Var, js5 js5Var) {
        return new qs5(ns5Var, js5Var);
    }

    @Override
    public final Object mo4get() {
        return new rp5(Executors.newSingleThreadExecutor(), (byte) 1);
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

    @Override
    public final nd8 m() {
        return new qs5(ns5.o, null);
    }

    @Override
    public final h2d n(Class cls, b63 b63Var) {
        b63Var.getClass();
        return new gy4(true);
    }

    @Override
    public final int o(int i, int i2, int i3) {
        return i << 1;
    }

    @Override
    public final h2d q(xl2 xl2Var, b63 b63Var) {
        return cyb.a(this, xl2Var, b63Var);
    }

    @Override
    public final Object x(pp2 pp2Var) {
        return new i7e((mje) pp2Var.b(mje.class), (mb4) pp2Var.b(mb4.class));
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
