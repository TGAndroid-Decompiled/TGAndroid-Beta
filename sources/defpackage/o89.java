package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class o89 implements mf4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public n89 b;

    public o89(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        ip2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.o89.b():java.lang.String");
    }
}
