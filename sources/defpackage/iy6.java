package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;
public final class iy6 extends IOException {
    public final w93 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public iy6(w93 w93Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = w93Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
