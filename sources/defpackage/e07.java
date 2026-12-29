package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;
public final class e07 extends IOException {
    public final o93 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public e07(o93 o93Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = o93Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
