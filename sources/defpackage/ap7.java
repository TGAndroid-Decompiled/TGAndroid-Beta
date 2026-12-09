package defpackage;

import java.io.File;
public final class ap7 implements ax5 {
    public static final yje j = new Object();
    public final tz2 a;
    public final File b;
    public final uj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final xp7 g;
    public final gpb h;
    public final gpb i;

    public ap7(tz2 tz2Var, File file) {
        tz2Var.getClass();
        this.a = tz2Var;
        this.b = file;
        Object obj = dp7.b;
        this.c = new uj1(new ja3(file, null, (byte) 1), g54.a, -2, g21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new xp7();
        this.h = new gpb(new xo7(this, (byte) 1));
        this.i = new gpb(new xo7(this, (byte) 0));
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
    public final Object a(wa3 wa3Var) {
        if (this.i.b != dl5.d) {
            return new Integer(cna.b.nativeIncrementAndGetCounterValue(((cna) this.i.getValue()).a));
        }
        return x3e.c(this.a, new wo7(this, null, (byte) 1), wa3Var);
    }

    @Override
    public final Object b(gz2 gz2Var) {
        if (this.i.b != dl5.d) {
            return new Integer(cna.b.nativeGetCounterValue(((cna) this.i.getValue()).a));
        }
        return x3e.c(this.a, new wo7(this, null, (byte) 0), gz2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.fv4 r9, defpackage.gz2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap7.c(fv4, gz2):java.lang.Object");
    }

    @Override
    public final wp4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.tv4 r18, defpackage.gz2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ap7.e(tv4, gz2):java.lang.Object");
    }
}
