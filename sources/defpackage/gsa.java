package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class gsa {
    public static final String b;
    public static final String c;
    public final hsa a;

    static {
        e67.a("media3.session");
        String str = swc.a;
        b = "0";
        c = "1";
    }

    public gsa(int i, String str, nc7 nc7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new hsa(i, str, nc7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gsa)) {
            return false;
        }
        return this.a.equals(((gsa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
