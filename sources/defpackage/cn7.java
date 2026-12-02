package defpackage;

import java.io.File;
public final class cn7 implements iv5 {
    public static final lhe j = new Object();
    public final jz2 a;
    public final File b;
    public final kj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final zn7 g;
    public final pmb h;
    public final pmb i;

    public cn7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = fn7.b;
        this.c = new kj1(new z93(file, null, (byte) 1), x44.a, -2, v11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new zn7();
        this.h = new pmb(new zm7(this, (byte) 1));
        this.i = new pmb(new zm7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ig.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(ma3 ma3Var) {
        if (this.i.b != kj5.d) {
            return new Integer(nka.b.nativeIncrementAndGetCounterValue(((nka) this.i.getValue()).a));
        }
        return k1e.c(this.a, new ym7(this, null, (byte) 1), ma3Var);
    }

    @Override
    public final Object b(wy2 wy2Var) {
        if (this.i.b != kj5.d) {
            return new Integer(nka.b.nativeGetCounterValue(((nka) this.i.getValue()).a));
        }
        return k1e.c(this.a, new ym7(this, null, (byte) 0), wy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.mu4 r9, defpackage.wy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.c(mu4, wy2):java.lang.Object");
    }

    @Override
    public final fp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.av4 r18, defpackage.wy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.e(av4, wy2):java.lang.Object");
    }
}
