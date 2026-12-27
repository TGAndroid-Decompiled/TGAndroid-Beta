package defpackage;

import java.io.File;
public final class rw7 implements b46 {
    public static final ju7 j = new Object();
    public final c23 a;
    public final File b;
    public final il1 c;
    public final String d;
    public final String e;
    public final String f;
    public final sx7 g;
    public final w0c h;
    public final w0c i;

    public rw7(c23 c23Var, File file) {
        c23Var.getClass();
        this.a = c23Var;
        this.b = file;
        Object obj = uw7.b;
        this.c = new il1(new xc3(file, null, (byte) 1), p94.a, -2, s31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new sx7();
        this.h = new w0c(new ow7(this, (byte) 1));
        this.i = new w0c(new ow7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                yz.b(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(kd3 kd3Var) {
        if (this.i.b != yhg.c) {
            return new Integer(qxa.b.nativeIncrementAndGetCounterValue(((qxa) this.i.getValue()).a));
        }
        return i2g.c(this.a, new nw7(this, null, (byte) 1), kd3Var);
    }

    @Override
    public final Object b(p13 p13Var) {
        if (this.i.b != yhg.c) {
            return new Integer(qxa.b.nativeGetCounterValue(((qxa) this.i.getValue()).a));
        }
        return i2g.c(this.a, new nw7(this, null, (byte) 0), p13Var);
    }

    @Override
    public final java.lang.Object c(defpackage.w05 r9, defpackage.p13 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw7.c(w05, p13):java.lang.Object");
    }

    @Override
    public final cv4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.k15 r18, defpackage.p13 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rw7.e(k15, p13):java.lang.Object");
    }
}
