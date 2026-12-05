package defpackage;

import java.io.File;
public final class nn7 implements rv5 {
    public static final aje j = new Object();
    public final jz2 a;
    public final File b;
    public final kj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ko7 g;
    public final cob h;
    public final cob i;

    public nn7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = qn7.b;
        this.c = new kj1(new z93(file, null, (byte) 1), y44.a, -2, w11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new ko7();
        this.h = new cob(new kn7(this, (byte) 1));
        this.i = new cob(new kn7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jg.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(ma3 ma3Var) {
        if (this.i.b != tj5.d) {
            return new Integer(ula.b.nativeIncrementAndGetCounterValue(((ula) this.i.getValue()).a));
        }
        return z2e.c(this.a, new jn7(this, null, (byte) 1), ma3Var);
    }

    @Override
    public final Object b(wy2 wy2Var) {
        if (this.i.b != tj5.d) {
            return new Integer(ula.b.nativeGetCounterValue(((ula) this.i.getValue()).a));
        }
        return z2e.c(this.a, new jn7(this, null, (byte) 0), wy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.vu4 r9, defpackage.wy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn7.c(vu4, wy2):java.lang.Object");
    }

    @Override
    public final op4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.jv4 r18, defpackage.wy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nn7.e(jv4, wy2):java.lang.Object");
    }
}
