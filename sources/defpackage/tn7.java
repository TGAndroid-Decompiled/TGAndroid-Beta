package defpackage;

import java.io.File;
public final class tn7 implements wv5 {
    public static final fje j = new Object();
    public final oz2 a;
    public final File b;
    public final qj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final qo7 g;
    public final kob h;
    public final kob i;

    public tn7(oz2 oz2Var, File file) {
        oz2Var.getClass();
        this.a = oz2Var;
        this.b = file;
        Object obj = wn7.b;
        this.c = new qj1(new ea3(file, null, (byte) 1), c54.a, -2, b21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new qo7();
        this.h = new kob(new qn7(this, (byte) 1));
        this.i = new kob(new qn7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                pg.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(ra3 ra3Var) {
        if (this.i.b != zj5.d) {
            return new Integer(gma.b.nativeIncrementAndGetCounterValue(((gma) this.i.getValue()).a));
        }
        return e3e.c(this.a, new pn7(this, null, (byte) 1), ra3Var);
    }

    @Override
    public final Object b(bz2 bz2Var) {
        if (this.i.b != zj5.d) {
            return new Integer(gma.b.nativeGetCounterValue(((gma) this.i.getValue()).a));
        }
        return e3e.c(this.a, new pn7(this, null, (byte) 0), bz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.av4 r9, defpackage.bz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn7.c(av4, bz2):java.lang.Object");
    }

    @Override
    public final qp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.ov4 r18, defpackage.bz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn7.e(ov4, bz2):java.lang.Object");
    }
}
