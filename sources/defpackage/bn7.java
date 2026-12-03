package defpackage;

import java.io.File;
public final class bn7 implements hv5 {
    public static final khe j = new Object();
    public final jz2 a;
    public final File b;
    public final kj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final yn7 g;
    public final omb h;
    public final omb i;

    public bn7(jz2 jz2Var, File file) {
        jz2Var.getClass();
        this.a = jz2Var;
        this.b = file;
        Object obj = en7.b;
        this.c = new kj1(new z93(file, null, (byte) 1), x44.a, -2, v11.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new yn7();
        this.h = new omb(new ym7(this, (byte) 1));
        this.i = new omb(new ym7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ig.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(ma3 ma3Var) {
        if (this.i.b != jj5.d) {
            return new Integer(mka.b.nativeIncrementAndGetCounterValue(((mka) this.i.getValue()).a));
        }
        return j1e.c(this.a, new xm7(this, null, (byte) 1), ma3Var);
    }

    @Override
    public final Object b(wy2 wy2Var) {
        if (this.i.b != jj5.d) {
            return new Integer(mka.b.nativeGetCounterValue(((mka) this.i.getValue()).a));
        }
        return j1e.c(this.a, new xm7(this, null, (byte) 0), wy2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.lu4 r9, defpackage.wy2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.c(lu4, wy2):java.lang.Object");
    }

    @Override
    public final ep4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.zu4 r18, defpackage.wy2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bn7.e(zu4, wy2):java.lang.Object");
    }
}
