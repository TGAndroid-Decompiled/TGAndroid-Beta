package defpackage;

import java.io.File;
public final class pp7 implements zx5 {
    public static final yle j = new Object();
    public final d03 a;
    public final File b;
    public final vj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final mq7 g;
    public final arb h;
    public final arb i;

    public pp7(d03 d03Var, File file) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = file;
        Object obj = sp7.b;
        this.c = new vj1(new va3(file, null, (byte) 1), v54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new mq7();
        this.h = new arb(new mp7(this, (byte) 1));
        this.i = new arb(new mp7(this, (byte) 0));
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
    public final Object a(ib3 ib3Var) {
        if (this.i.b != cm5.d) {
            return new Integer(koa.b.nativeIncrementAndGetCounterValue(((koa) this.i.getValue()).a));
        }
        return w5e.c(this.a, new lp7(this, null, (byte) 1), ib3Var);
    }

    @Override
    public final Object b(qz2 qz2Var) {
        if (this.i.b != cm5.d) {
            return new Integer(koa.b.nativeGetCounterValue(((koa) this.i.getValue()).a));
        }
        return w5e.c(this.a, new lp7(this, null, (byte) 0), qz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.vv4 r9, defpackage.qz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp7.c(vv4, qz2):java.lang.Object");
    }

    @Override
    public final kq4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.jw4 r18, defpackage.qz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pp7.e(jw4, qz2):java.lang.Object");
    }
}
