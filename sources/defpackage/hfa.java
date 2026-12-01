package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class hfa {
    public static final String b;
    public static final String c;
    public final ifa a;

    static {
        kw6.a("media3.session");
        String str = jhc.a;
        b = "0";
        c = "1";
    }

    public hfa(int i, String str, w27 w27Var, Bundle bundle, MediaSession.Token token) {
        this.a = new ifa(i, str, w27Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof hfa)) {
            return false;
        }
        return this.a.equals(((hfa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
