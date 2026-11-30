package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class dea {
    public static final String b;
    public static final String c;
    public final eea a;

    static {
        mv6.a("media3.session");
        String str = egc.a;
        b = "0";
        c = "1";
    }

    public dea(int i, String str, x17 x17Var, Bundle bundle, MediaSession.Token token) {
        this.a = new eea(i, str, x17Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dea)) {
            return false;
        }
        return this.a.equals(((dea) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
