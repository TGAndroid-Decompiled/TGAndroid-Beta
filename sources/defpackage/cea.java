package defpackage;

import android.media.session.MediaSession;
import android.os.Bundle;
public final class cea {
    public static final String b;
    public static final String c;
    public final dea a;

    static {
        xw6.a("media3.session");
        String str = pjf.a;
        b = "0";
        c = "1";
    }

    public cea(int i, String str, i37 i37Var, Bundle bundle, MediaSession.Token token) {
        this.a = new dea(i, str, i37Var, bundle, token);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof cea)) {
            return false;
        }
        return this.a.equals(((cea) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a.toString();
    }
}
