package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class rja {
    public static final String b;
    public static final String c;
    public final sja a;

    static {
        mz6.a("media3.session");
        String str = pmc.a;
        b = "0";
        c = "1";
    }

    public rja(int i, String str, x57 x57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new sja(i, str, x57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof rja)) {
            return false;
        }
        return this.a.equals(((rja) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
