package defpackage;

import android.net.Uri;
import java.util.Map;
public final class nb3 {
    public Uri a;
    public byte b;
    public byte[] c;
    public Map d;
    public long e;
    public long f;
    public String g;
    public byte h;

    public final ob3 a() {
        nif.l(this.a, "The uri must be set.");
        return new ob3(this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
    }
}
