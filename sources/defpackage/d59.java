package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class d59 implements ae4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public c59 b;

    public d59(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        lo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d59.b():java.lang.String");
    }
}
