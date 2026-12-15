package defpackage;

import java.util.Arrays;
public final class kjf {
    public final hjf a;
    public final Integer b;

    public kjf(ugc ugcVar) {
        this.a = (hjf) ugcVar.b;
        this.b = (Integer) ugcVar.c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kjf)) {
            return false;
        }
        kjf kjfVar = (kjf) obj;
        if (l6f.a(this.a, kjfVar.a) && l6f.a(this.b, kjfVar.b) && l6f.a(null, null) && l6f.a(null, null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b, null, null});
    }
}
