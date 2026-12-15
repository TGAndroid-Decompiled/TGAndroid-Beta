package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class p99 implements ag4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public o99 b;

    public p99(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        up2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p99.b():java.lang.String");
    }
}
