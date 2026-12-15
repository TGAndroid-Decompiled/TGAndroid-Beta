package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class nja {
    public static final String b;
    public static final String c;
    public final oja a;

    static {
        iz6.a("media3.session");
        String str = gmc.a;
        b = "0";
        c = "1";
    }

    public nja(int i, String str, t57 t57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new oja(i, str, t57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof nja)) {
            return false;
        }
        return this.a.equals(((nja) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
