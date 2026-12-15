package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class qja {
    public static final String b;
    public static final String c;
    public final rja a;

    static {
        lz6.a("media3.session");
        String str = nmc.a;
        b = "0";
        c = "1";
    }

    public qja(int i, String str, w57 w57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new rja(i, str, w57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof qja)) {
            return false;
        }
        return this.a.equals(((qja) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
