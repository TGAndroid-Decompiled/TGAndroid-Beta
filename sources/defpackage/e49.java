package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class e49 implements fd4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public d49 b;

    public e49(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        tn2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e49.b():java.lang.String");
    }
}
