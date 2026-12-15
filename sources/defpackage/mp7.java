package defpackage;

import java.io.File;
public final class mp7 implements wx5 {
    public static final ule j = new Object();
    public final d03 a;
    public final File b;
    public final vj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final jq7 g;
    public final uqb h;
    public final uqb i;

    public mp7(d03 d03Var, File file) {
        d03Var.getClass();
        this.a = d03Var;
        this.b = file;
        Object obj = pp7.b;
        this.c = new vj1(new va3(file, null, (byte) 1), u54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new jq7();
        this.h = new uqb(new jp7(this, (byte) 1));
        this.i = new uqb(new jp7(this, (byte) 0));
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
        if (this.i.b != zl5.d) {
            return new Integer(hoa.b.nativeIncrementAndGetCounterValue(((hoa) this.i.getValue()).a));
        }
        return s5e.c(this.a, new ip7(this, null, (byte) 1), ib3Var);
    }

    @Override
    public final Object b(qz2 qz2Var) {
        if (this.i.b != zl5.d) {
            return new Integer(hoa.b.nativeGetCounterValue(((hoa) this.i.getValue()).a));
        }
        return s5e.c(this.a, new ip7(this, null, (byte) 0), qz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.sv4 r9, defpackage.qz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp7.c(sv4, qz2):java.lang.Object");
    }

    @Override
    public final jq4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.gw4 r18, defpackage.qz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mp7.e(gw4, qz2):java.lang.Object");
    }
}
