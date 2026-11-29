package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class dda {
    public static final String b;
    public static final String c;
    public final eda a;

    static {
        ev6.a("media3.session");
        String str = ifc.a;
        b = "0";
        c = "1";
    }

    public dda(int i, String str, p17 p17Var, Bundle bundle, MediaSession.Token token) {
        this.a = new eda(i, str, p17Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dda)) {
            return false;
        }
        return this.a.equals(((dda) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
