package defpackage;

import java.io.File;
import java.nio.charset.Charset;
public final class a69 implements we4 {
    public static final Charset c = Charset.forName("UTF-8");
    public final File a;
    public z59 b;

    public a69(File file) {
        this.a = file;
    }

    @Override
    public final void a() {
        yo2.b(this.b, "There was a problem closing the Crashlytics log file.");
        this.b = null;
    }

    @Override
    public final java.lang.String b() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a69.b():java.lang.String");
    }
}
