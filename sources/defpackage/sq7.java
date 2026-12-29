package defpackage;

import java.io.File;
public final class sq7 implements oy5 {
    public static final d8i j = new d8i((byte) 23);
    public final jz2 a;
    public final File b;
    public final yj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final tr7 g;
    public final grb h;
    public final grb i;

    public sq7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = vq7.b;
        this.c = new yj1(new ba3(file, null, (byte) 1), a64.a, -2, r21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new tr7();
        this.h = new grb(new pq7(this, (byte) 1));
        this.i = new grb(new pq7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                jz.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(oa3 oa3Var) {
        if (this.i.b != ach.c) {
            return new Integer(bpa.b.nativeIncrementAndGetCounterValue(((bpa) this.i.getValue()).a));
        }
        return uwg.c(this.a, new oq7(this, null, (byte) 1), oa3Var);
    }

    @Override
    public final Object b(wy2 wy2Var) {
        if (this.i.b != ach.c) {
            return new Integer(bpa.b.nativeGetCounterValue(((bpa) this.i.getValue()).a));
        }
        return uwg.c(this.a, new oq7(this, null, (byte) 0), wy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.xw4 r9, defpackage.wy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq7.c(xw4, wy2):java.lang.Object");
    }

    @Override
    public final fr4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.lx4 r18, defpackage.wy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sq7.e(lx4, wy2):java.lang.Object");
    }
}
