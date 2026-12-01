package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class efa {
    public static final String b;
    public static final String c;
    public final ffa a;

    static {
        jw6.a("media3.session");
        String str = ghc.a;
        b = "0";
        c = "1";
    }

    public efa(int i, String str, v27 v27Var, Bundle bundle, MediaSession.Token token) {
        this.a = new ffa(i, str, v27Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof efa)) {
            return false;
        }
        return this.a.equals(((efa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
