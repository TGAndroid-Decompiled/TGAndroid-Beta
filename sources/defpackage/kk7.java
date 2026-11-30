package defpackage;

import java.io.File;
public final class kk7 implements ns5 {
    public static final pde j = new Object();
    public final vx2 a;
    public final File b;
    public final li1 c;
    public final String d;
    public final String e;
    public final String f;
    public final hl7 g;
    public final jjb h;
    public final jjb i;

    public kk7(vx2 vx2Var, File file) {
        vx2Var.getClass();
        this.a = vx2Var;
        this.b = file;
        Object obj = nk7.b;
        this.c = new li1(new j83(file, null, (byte) 1), d34.a, -2, y01.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new hl7();
        this.h = new jjb(new hk7(this, (byte) 1));
        this.i = new jjb(new hk7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ag.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(w83 w83Var) {
        if (this.i.b != og5.d) {
            return new Integer(lha.b.nativeIncrementAndGetCounterValue(((lha) this.i.getValue()).a));
        }
        return cxd.c(this.a, new gk7(this, null, (byte) 1), w83Var);
    }

    @Override
    public final Object b(ix2 ix2Var) {
        if (this.i.b != og5.d) {
            return new Integer(lha.b.nativeGetCounterValue(((lha) this.i.getValue()).a));
        }
        return cxd.c(this.a, new gk7(this, null, (byte) 0), ix2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.rs4 r9, defpackage.ix2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk7.c(rs4, ix2):java.lang.Object");
    }

    @Override
    public final jn4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.ft4 r18, defpackage.ix2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk7.e(ft4, ix2):java.lang.Object");
    }
}
