package defpackage;

import java.io.File;
public final class cn7 implements jv5 {
    public static final khe j = new Object();
    public final kz2 a;
    public final File b;
    public final lj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final zn7 g;
    public final pmb h;
    public final pmb i;

    public cn7(kz2 kz2Var, File file) {
        kz2Var.getClass();
        this.a = kz2Var;
        this.b = file;
        Object obj = fn7.b;
        this.c = new lj1(new aa3(file, null, (byte) 1), y44.a, -2, w11.a, (byte) 0);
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
                jg.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(na3 na3Var) {
        if (this.i.b != lj5.d) {
            return new Integer(nka.b.nativeIncrementAndGetCounterValue(((nka) this.i.getValue()).a));
        }
        return j1e.c(this.a, new ym7(this, null, (byte) 1), na3Var);
    }

    @Override
    public final Object b(xy2 xy2Var) {
        if (this.i.b != lj5.d) {
            return new Integer(nka.b.nativeGetCounterValue(((nka) this.i.getValue()).a));
        }
        return j1e.c(this.a, new ym7(this, null, (byte) 0), xy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.nu4 r9, defpackage.xy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.c(nu4, xy2):java.lang.Object");
    }

    @Override
    public final gp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.bv4 r18, defpackage.xy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cn7.e(bv4, xy2):java.lang.Object");
    }
}
