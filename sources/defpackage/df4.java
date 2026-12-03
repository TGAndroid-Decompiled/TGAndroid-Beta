package defpackage;

import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
public class df4 implements il2 {
    public final File a;
    public final eea b;
    public final AtomicBoolean c;

    public df4(File file, eea eeaVar) {
        eeaVar.getClass();
        this.a = file;
        this.b = eeaVar;
        this.c = new AtomicBoolean(false);
    }

    public static java.lang.Object a(defpackage.df4 r7, defpackage.xy2 r8) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.df4.a(df4, xy2):java.lang.Object");
    }

    @Override
    public final void close() {
        this.c.set(true);
    }
}
