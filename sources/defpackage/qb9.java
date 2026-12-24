package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class qb9 implements ag4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public pb9 b;

    public qb9(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        sp2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qb9.b():java.lang.String");
    }
}
