package defpackage;

import java.io.File;
public final class hw7 implements g46 {
    public static final zt7 j = new Object();
    public final i23 a;
    public final File b;
    public final ml1 c;
    public final String d;
    public final String e;
    public final String f;
    public final ix7 g;
    public final wzb h;
    public final wzb i;

    public hw7(i23 i23Var, File file) {
        i23Var.getClass();
        this.a = i23Var;
        this.b = file;
        Object obj = kw7.b;
        this.c = new ml1(new dd3(file, null, (byte) 1), t94.a, -2, w31.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new ix7();
        this.h = new wzb(new ew7(this, (byte) 1));
        this.i = new wzb(new ew7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                a00.e(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(qd3 qd3Var) {
        if (this.i.b != jxe.c) {
            return new Integer(ywa.b.nativeIncrementAndGetCounterValue(((ywa) this.i.getValue()).a));
        }
        return the.c(this.a, new dw7(this, null, (byte) 1), qd3Var);
    }

    @Override
    public final Object b(v13 v13Var) {
        if (this.i.b != jxe.c) {
            return new Integer(ywa.b.nativeGetCounterValue(((ywa) this.i.getValue()).a));
        }
        return the.c(this.a, new dw7(this, null, (byte) 0), v13Var);
    }

    @Override
    public final java.lang.Object c(defpackage.a15 r9, defpackage.v13 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw7.c(a15, v13):java.lang.Object");
    }

    @Override
    public final gv4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.o15 r18, defpackage.v13 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hw7.e(o15, v13):java.lang.Object");
    }
}
