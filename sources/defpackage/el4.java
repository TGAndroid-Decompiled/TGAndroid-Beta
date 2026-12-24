package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class el4 implements jo2 {
    public final File a;
    public final jra b;
    public final AtomicBoolean c;

    public el4(File file, jra jraVar) {
        jraVar.getClass();
        this.a = file;
        this.b = jraVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.el4 r7, defpackage.y13 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el4.a(el4, y13):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
