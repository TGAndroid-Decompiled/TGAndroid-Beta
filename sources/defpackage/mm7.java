package defpackage;

import java.io.File;
public final class mm7 implements ou5 {
    public static final mge j = new Object();
    public final qy2 a;
    public final File b;
    public final xi1 c;
    public final String d;
    public final String e;
    public final String f;
    public final jn7 g;
    public final vlb h;
    public final vlb i;

    public mm7(qy2 qy2Var, File file) {
        qy2Var.getClass();
        this.a = qy2Var;
        this.b = file;
        Object obj = pm7.b;
        this.c = new xi1(new g93(file, null, (byte) 1), d44.a, -2, j11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new jn7();
        this.h = new vlb(new jm7(this, (byte) 1));
        this.i = new vlb(new jm7(this, (byte) 0));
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
        if (this.i.b != qi5.d) {
            return new Integer(wja.b.nativeIncrementAndGetCounterValue(((wja) this.i.getValue()).a));
        }
        return j0e.c(this.a, new im7(this, null, (byte) 1), t93Var);
    }

    @Override
    public final Object b(dy2 dy2Var) {
        if (this.i.b != qi5.d) {
            return new Integer(wja.b.nativeGetCounterValue(((wja) this.i.getValue()).a));
        }
        return j0e.c(this.a, new im7(this, null, (byte) 0), dy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.tt4 r9, defpackage.dy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.c(tt4, dy2):java.lang.Object");
    }

    @Override
    public final mo4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.hu4 r18, defpackage.dy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.e(hu4, dy2):java.lang.Object");
    }
}
