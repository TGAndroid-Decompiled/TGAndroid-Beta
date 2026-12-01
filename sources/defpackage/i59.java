package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class i59 implements ae4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public h59 b;

    public i59(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        lo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i59.b():java.lang.String");
    }
}
