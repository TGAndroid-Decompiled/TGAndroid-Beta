package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;
public final class c67 extends IOException {
    public final sc3 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public c67(sc3 sc3Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = sc3Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
