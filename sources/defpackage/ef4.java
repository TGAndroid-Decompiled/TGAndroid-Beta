package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class ef4 implements il2 {
    public final File a;
    public final fea b;
    public final AtomicBoolean c;

    public ef4(File file, fea feaVar) {
        feaVar.getClass();
        this.a = file;
        this.b = feaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.ef4 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ef4.a(ef4, xy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
