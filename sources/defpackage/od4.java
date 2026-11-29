package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class od4 implements al2 {
    public final File a;
    public final lba b;
    public final AtomicBoolean c;

    public od4(File file, lba lbaVar) {
        lbaVar.getClass();
        this.a = file;
        this.b = lbaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.od4 r7, defpackage.gy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.od4.a(od4, gy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
