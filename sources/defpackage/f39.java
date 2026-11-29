package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class f39 implements gd4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public e39 b;

    public f39(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        po2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f39.b():java.lang.String");
    }
}
