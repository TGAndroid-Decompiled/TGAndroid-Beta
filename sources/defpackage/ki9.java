package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class ki9 implements uk4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public ji9 b;

    public ki9(File file) {
        this.a = file;
    }

    @Override
    public final void b() {
        bs2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String c() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ki9.c():java.lang.String");
    }
}
