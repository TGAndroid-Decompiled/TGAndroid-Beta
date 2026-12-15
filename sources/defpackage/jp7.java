package defpackage;

import java.io.File;
public final class jp7 implements ux5 {
    public static final kle j = new Object();
    public final d03 a;
    public final File b;
    public final vj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final gq7 g;
    public final nqb h;
    public final nqb i;

    public jp7(d03 d03Var, File file) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = file;
        Object obj = mp7.b;
        this.c = new vj1(new va3(file, null, (byte) 1), s54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new gq7();
        this.h = new nqb(new gp7(this, (byte) 1));
        this.i = new nqb(new gp7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                vg.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(ib3 ib3Var) {
        if (this.i.b != xl5.d) {
            return new Integer(eoa.b.nativeIncrementAndGetCounterValue(((eoa) this.i.getValue()).a));
        }
        return i5e.c(this.a, new fp7(this, null, (byte) 1), ib3Var);
    }

    @Override
    public final Object b(qz2 qz2Var) {
        if (this.i.b != xl5.d) {
            return new Integer(eoa.b.nativeGetCounterValue(((eoa) this.i.getValue()).a));
        }
        return i5e.c(this.a, new fp7(this, null, (byte) 0), qz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.qv4 r9, defpackage.qz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp7.c(qv4, qz2):java.lang.Object");
    }

    @Override
    public final hq4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.ew4 r18, defpackage.qz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jp7.e(ew4, qz2):java.lang.Object");
    }
}
