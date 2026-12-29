package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class kka {
    public static final String b;
    public static final String c;
    public final lka a;

    static {
        v07.a("media3.session");
        String str = lbf.a;
        b = "0";
        c = "1";
    }

    public kka(int i, String str, f77 f77Var, Bundle bundle, MediaSession.Token token) {
        this.a = new lka(i, str, f77Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kka)) {
            return false;
        }
        return this.a.equals(((kka) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
