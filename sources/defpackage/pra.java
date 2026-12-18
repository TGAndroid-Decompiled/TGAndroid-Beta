package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class pra {
    public static final String b;
    public static final String c;
    public final qra a;

    static {
        h57.a("media3.session");
        String str = ovc.a;
        b = "0";
        c = "1";
    }

    public pra(int i, String str, pb7 pb7Var, Bundle bundle, MediaSession.Token token) {
        this.a = new qra(i, str, pb7Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof pra)) {
            return false;
        }
        return this.a.equals(((pra) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
