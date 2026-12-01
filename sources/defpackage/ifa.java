package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class ifa {
    public static final String b;
    public static final String c;
    public final jfa a;

    static {
        jw6.a("media3.session");
        String str = mhc.a;
        b = "0";
        c = "1";
    }

    public ifa(int i, String str, v27 v27Var, Bundle bundle, MediaSession.Token token) {
        this.a = new jfa(i, str, v27Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ifa)) {
            return false;
        }
        return this.a.equals(((ifa) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
