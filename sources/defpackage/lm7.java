package defpackage;

import java.io.File;
public final class lm7 implements nu5 {
    public static final jge j = new Object();
    public final qy2 a;
    public final File b;
    public final xi1 c;
    public final String d;
    public final String e;
    public final String f;
    public final in7 g;
    public final slb h;
    public final slb i;

    public lm7(qy2 qy2Var, File file) {
        qy2Var.getClass();
        this.a = qy2Var;
        this.b = file;
        Object obj = om7.b;
        this.c = new xi1(new g93(file, null, (byte) 1), c44.a, -2, j11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new in7();
        this.h = new slb(new im7(this, (byte) 1));
        this.i = new slb(new im7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ag.g(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(t93 t93Var) {
        if (this.i.b != pi5.d) {
            return new Integer(tja.b.nativeIncrementAndGetCounterValue(((tja) this.i.getValue()).a));
        }
        return g0e.c(this.a, new hm7(this, null, (byte) 1), t93Var);
    }

    @Override
    public final Object b(dy2 dy2Var) {
        if (this.i.b != pi5.d) {
            return new Integer(tja.b.nativeGetCounterValue(((tja) this.i.getValue()).a));
        }
        return g0e.c(this.a, new hm7(this, null, (byte) 0), dy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.st4 r9, defpackage.dy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm7.c(st4, dy2):java.lang.Object");
    }

    @Override
    public final lo4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.gu4 r18, defpackage.dy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lm7.e(gu4, dy2):java.lang.Object");
    }
}
