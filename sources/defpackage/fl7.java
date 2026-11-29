package defpackage;

import java.io.File;
public final class fl7 implements it5 {
    public static final dee j = new Object();
    public final sy2 a;
    public final File b;
    public final jj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final cm7 g;
    public final tjb h;
    public final tjb i;

    public fl7(sy2 sy2Var, File file) {
        sy2Var.getClass();
        this.a = sy2Var;
        this.b = file;
        Object obj = il7.b;
        this.c = new jj1(new i93(file, null, (byte) 1), z34.a, -2, x11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new cm7();
        this.h = new tjb(new cl7(this, (byte) 1));
        this.i = new tjb(new cl7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                bh.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(v93 v93Var) {
        if (this.i.b != jh5.d) {
            return new Integer(sha.b.nativeIncrementAndGetCounterValue(((sha) this.i.getValue()).a));
        }
        return vxd.c(this.a, new bl7(this, null, (byte) 1), v93Var);
    }

    @Override
    public final Object b(fy2 fy2Var) {
        if (this.i.b != jh5.d) {
            return new Integer(sha.b.nativeGetCounterValue(((sha) this.i.getValue()).a));
        }
        return vxd.c(this.a, new bl7(this, null, (byte) 0), fy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.ws4 r9, defpackage.fy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl7.c(ws4, fy2):java.lang.Object");
    }

    @Override
    public final pn4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.kt4 r18, defpackage.fy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fl7.e(kt4, fy2):java.lang.Object");
    }
}
