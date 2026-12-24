package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class jg4 implements dm2 {
    public final File a;
    public final rja b;
    public final AtomicBoolean c;

    public jg4(File file, rja rjaVar) {
        rjaVar.getClass();
        this.a = file;
        this.b = rjaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.jg4 r7, defpackage.oz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jg4.a(jg4, oz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
