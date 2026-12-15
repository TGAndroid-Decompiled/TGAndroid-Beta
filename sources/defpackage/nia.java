package defpackage;

import j$.util.Objects;
import java.util.HashSet;
public final class nia {
    public static final nia b = new nia(new HashSet());
    public static final String c;
    public final kv5 a;

    static {
        String str = nmc.a;
        c = "0";
    }

    public nia(HashSet hashSet) {
        this.a = kv5.q(hashSet);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nia)) {
            return false;
        }
        return this.a.equals(((nia) obj).a);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }
}
