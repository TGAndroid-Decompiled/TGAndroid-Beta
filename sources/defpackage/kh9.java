package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class kh9 implements sk4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public jh9 b;

    public kh9(File file) {
        this.a = file;
    }

    @Override
    public final void b() {
        zr2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kh9.c():java.lang.String");
    }
}
