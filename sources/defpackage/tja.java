package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class tja {
    public static final String b;
    public static final String c;
    public final uja a;

    static {
        oz6.a("media3.session");
        String str = smc.a;
        b = "0";
        c = "1";
    }

    public tja(int i, String str, z57 z57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new uja(i, str, z57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof tja)) {
            return false;
        }
        return this.a.equals(((tja) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
