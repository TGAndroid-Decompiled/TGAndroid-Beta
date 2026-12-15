package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class s99 implements cg4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public r99 b;

    public s99(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        up2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s99.b():java.lang.String");
    }
}
