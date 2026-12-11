package defpackage;

import java.io.File;
public final class no7 implements yw5 {
    public static final rje j = new Object();
    public final qz2 a;
    public final File b;
    public final sj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final kp7 g;
    public final cpb h;
    public final cpb i;

    public no7(qz2 qz2Var, File file) {
        qz2Var.getClass();
        this.a = qz2Var;
        this.b = file;
        Object obj = qo7.b;
        this.c = new sj1(new ha3(file, null, (byte) 1), e54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new kp7();
        this.h = new cpb(new ko7(this, (byte) 1));
        this.i = new cpb(new ko7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                ug.f(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(ua3 ua3Var) {
        if (this.i.b != cl5.d) {
            return new Integer(vma.b.nativeIncrementAndGetCounterValue(((vma) this.i.getValue()).a));
        }
        return q3e.c(this.a, new jo7(this, null, (byte) 1), ua3Var);
    }

    @Override
    public final Object b(dz2 dz2Var) {
        if (this.i.b != cl5.d) {
            return new Integer(vma.b.nativeGetCounterValue(((vma) this.i.getValue()).a));
        }
        return q3e.c(this.a, new jo7(this, null, (byte) 0), dz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.dv4 r9, defpackage.dz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no7.c(dv4, dz2):java.lang.Object");
    }

    @Override
    public final up4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.rv4 r18, defpackage.dz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.no7.e(rv4, dz2):java.lang.Object");
    }
}
