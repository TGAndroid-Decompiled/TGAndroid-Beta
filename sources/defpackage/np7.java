package defpackage;

import java.io.File;
public final class np7 implements ny5 {
    public static final k4i j = new k4i((byte) 23);
    public final hz2 a;
    public final File b;
    public final xj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final oq7 g;
    public final yob h;
    public final yob i;

    public np7(hz2 hz2Var, File file) {
        hz2Var.getClass();
        this.a = hz2Var;
        this.b = file;
        Object obj = qp7.b;
        this.c = new xj1(new aa3(file, null, (byte) 1), z54.a, -2, q21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new oq7();
        this.h = new yob(new kp7(this, (byte) 1));
        this.i = new yob(new kp7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jz.c(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(na3 na3Var) {
        if (this.i.b != g8h.c) {
            return new Integer(gna.b.nativeIncrementAndGetCounterValue(((gna) this.i.getValue()).a));
        }
        return atg.c(this.a, new jp7(this, null, (byte) 1), na3Var);
    }

    @Override
    public final Object b(uy2 uy2Var) {
        if (this.i.b != g8h.c) {
            return new Integer(gna.b.nativeGetCounterValue(((gna) this.i.getValue()).a));
        }
        return atg.c(this.a, new jp7(this, null, (byte) 0), uy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.ww4 r9, defpackage.uy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np7.c(ww4, uy2):java.lang.Object");
    }

    @Override
    public final er4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.kx4 r18, defpackage.uy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.np7.e(kx4, uy2):java.lang.Object");
    }
}
