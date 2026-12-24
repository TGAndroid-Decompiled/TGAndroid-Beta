package defpackage;

import java.io.File;
public final class rq7 implements ky5 {
    public static final gpe j = new Object();
    public final a03 a;
    public final File b;
    public final sj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final or7 g;
    public final gtb h;
    public final gtb i;

    public rq7(a03 a03Var, File file) {
        a03Var.getClass();
        this.a = a03Var;
        this.b = file;
        Object obj = uq7.b;
        this.c = new sj1(new qa3(file, null, (byte) 1), t54.a, -2, d21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new or7();
        this.h = new gtb(new oq7(this, (byte) 1));
        this.i = new gtb(new oq7(this, (byte) 0));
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
    public final Object a(db3 db3Var) {
        if (this.i.b != nm5.d) {
            return new Integer(iqa.b.nativeIncrementAndGetCounterValue(((iqa) this.i.getValue()).a));
        }
        return y8e.c(this.a, new nq7(this, null, (byte) 1), db3Var);
    }

    @Override
    public final Object b(nz2 nz2Var) {
        if (this.i.b != nm5.d) {
            return new Integer(iqa.b.nativeGetCounterValue(((iqa) this.i.getValue()).a));
        }
        return y8e.c(this.a, new nq7(this, null, (byte) 0), nz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.aw4 r9, defpackage.nz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.c(aw4, nz2):java.lang.Object");
    }

    @Override
    public final jq4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.ow4 r18, defpackage.nz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rq7.e(ow4, nz2):java.lang.Object");
    }
}
