package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class kia {
    public static final String b;
    public static final String c;
    public final lia a;

    static {
        zy6.a("media3.session");
        String str = wkc.a;
        b = "0";
        c = "1";
    }

    public kia(int i, String str, k57 k57Var, Bundle bundle, MediaSession.Token token) {
        this.a = new lia(i, str, k57Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof kia)) {
            return false;
        }
        return this.a.equals(((kia) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
