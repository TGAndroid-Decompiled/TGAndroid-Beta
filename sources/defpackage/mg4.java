package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class mg4 implements dm2 {
    public final File a;
    public final vha b;
    public final AtomicBoolean c;

    public mg4(File file, vha vhaVar) {
        vhaVar.getClass();
        this.a = file;
        this.b = vhaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.mg4 r7, defpackage.rz2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mg4.a(mg4, rz2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
