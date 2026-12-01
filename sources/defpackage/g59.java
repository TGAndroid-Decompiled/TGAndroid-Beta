package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class g59 implements be4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public f59 b;

    public g59(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        lo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.g59.b():java.lang.String");
    }
}
