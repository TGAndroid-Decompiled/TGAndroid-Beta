package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.util.Map;
public final class nu6 extends IOException {
    public final v83 a;
    public final Uri b;
    public final Map c;
    public final long d;

    public nu6(v83 v83Var, Uri uri, Map map, long j, Exception exc) {
        super(exc);
        this.a = v83Var;
        this.b = uri;
        this.c = map;
        this.d = j;
    }
}
