package defpackage;

import java.io.File;
public final class kv7 implements c36 {
    public static final bt7 j = new Object();
    public final i13 a;
    public final File b;
    public final pk1 c;
    public final String d;
    public final String e;
    public final String f;
    public final lw7 g;
    public final bzb h;
    public final bzb i;

    public kv7(i13 i13Var, File file) {
        i13Var.getClass();
        this.a = i13Var;
        this.b = file;
        Object obj = nv7.b;
        this.c = new pk1(new bc3(file, null, (byte) 1), o84.a, -2, y21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new lw7();
        this.h = new bzb(new hv7(this, (byte) 1));
        this.i = new bzb(new hv7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                wg.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(oc3 oc3Var) {
        if (this.i.b != ewe.c) {
            return new Integer(iwa.b.nativeIncrementAndGetCounterValue(((iwa) this.i.getValue()).a));
        }
        return lge.c(this.a, new gv7(this, null, (byte) 1), oc3Var);
    }

    @Override
    public final Object b(v03 v03Var) {
        if (this.i.b != ewe.c) {
            return new Integer(iwa.b.nativeGetCounterValue(((iwa) this.i.getValue()).a));
        }
        return lge.c(this.a, new gv7(this, null, (byte) 0), v03Var);
    }

    @Override
    public final java.lang.Object c(defpackage.xz4 r9, defpackage.v03 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv7.c(xz4, v03):java.lang.Object");
    }

    @Override
    public final du4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.l05 r18, defpackage.v03 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kv7.e(l05, v03):java.lang.Object");
    }
}
