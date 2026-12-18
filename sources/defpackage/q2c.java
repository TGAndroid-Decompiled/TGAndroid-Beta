package defpackage;

import java.util.Arrays;
public final class q2c implements yo {
    public static final q2c b = new q2c(null);
    public final String a;

    public q2c(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof q2c)) {
            return false;
        }
        return ghf.a(this.a, ((q2c) obj).a);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a});
    }
}
