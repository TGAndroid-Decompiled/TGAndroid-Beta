package defpackage;

import java.io.File;
public final class ml7 implements qt5 {
    public static final jfe j = new Object();
    public final xx2 a;
    public final File b;
    public final li1 c;
    public final String d;
    public final String e;
    public final String f;
    public final jm7 g;
    public final qkb h;
    public final qkb i;

    public ml7(xx2 xx2Var, File file) {
        xx2Var.getClass();
        this.a = xx2Var;
        this.b = file;
        Object obj = pl7.b;
        this.c = new li1(new m83(file, null, (byte) 1), g34.a, -2, y01.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new jm7();
        this.h = new qkb(new jl7(this, (byte) 1));
        this.i = new qkb(new jl7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                bg.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(z83 z83Var) {
        if (this.i.b != sh5.d) {
            return new Integer(ria.b.nativeIncrementAndGetCounterValue(((ria) this.i.getValue()).a));
        }
        return czd.c(this.a, new il7(this, null, (byte) 1), z83Var);
    }

    @Override
    public final Object b(kx2 kx2Var) {
        if (this.i.b != sh5.d) {
            return new Integer(ria.b.nativeGetCounterValue(((ria) this.i.getValue()).a));
        }
        return czd.c(this.a, new il7(this, null, (byte) 0), kx2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.ws4 r9, defpackage.kx2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml7.c(ws4, kx2):java.lang.Object");
    }

    @Override
    public final on4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.kt4 r18, defpackage.kx2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml7.e(kt4, kx2):java.lang.Object");
    }
}
