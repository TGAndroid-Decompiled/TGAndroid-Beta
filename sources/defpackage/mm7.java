package defpackage;

import java.io.File;
public final class mm7 implements ev5 {
    public static final wii j = new wii((byte) 23);
    public final ux2 a;
    public final File b;
    public final hj1 c;
    public final String d;
    public final String e;
    public final String f;
    public final on7 g;
    public final vjb h;
    public final vjb i;

    public mm7(ux2 ux2Var, File file) {
        ux2Var.getClass();
        this.a = ux2Var;
        this.b = file;
        Object obj = pm7.b;
        this.c = new hj1(new m83(file, null, (byte) 1), c44.a, -2, f21.a, (byte) 0);
        this.d = ".lock";
        this.e = ".version";
        this.f = "fcntl failed: EAGAIN";
        this.g = new on7();
        this.h = new vjb(new jm7(this, (byte) 1));
        this.i = new vjb(new jm7(this, (byte) 0));
    }

    public static void f(File file) {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (!parentFile.isDirectory()) {
                fz.c(file, "Unable to create parent directories of ");
                return;
            }
        }
        if (!file.exists()) {
            file.createNewFile();
        }
    }

    @Override
    public final Object a(z83 z83Var) {
        if (this.i.b != ojh.d) {
            return new Integer(pia.b.nativeIncrementAndGetCounterValue(((pia) this.i.getValue()).a));
        }
        return w4h.c(this.a, new im7(this, null, (byte) 1), z83Var);
    }

    @Override
    public final Object b(hx2 hx2Var) {
        if (this.i.b != ojh.d) {
            return new Integer(pia.b.nativeGetCounterValue(((pia) this.i.getValue()).a));
        }
        return w4h.c(this.a, new im7(this, null, (byte) 0), hx2Var);
    }

    @Override
    public final java.lang.Object c(defpackage.hu4 r9, defpackage.hx2 r10) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.c(hu4, hx2):java.lang.Object");
    }

    @Override
    public final to4 d() {
        return this.c;
    }

    @Override
    public final java.lang.Object e(defpackage.vu4 r18, defpackage.hx2 r19) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mm7.e(vu4, hx2):java.lang.Object");
    }
}
