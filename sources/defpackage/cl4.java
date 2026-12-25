package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class cl4 implements ho2 {
    public final File a;
    public final jqa b;
    public final AtomicBoolean c;

    public cl4(File file, jqa jqaVar) {
        jqaVar.getClass();
        this.a = file;
        this.b = jqaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.cl4 r7, defpackage.w13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cl4.a(cl4, w13):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
