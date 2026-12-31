package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class j7a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && j7a.class == obj.getClass()) {
                j7a j7aVar = (j7a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(j7aVar.c)) || Objects.equals(this.c, j7aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != j7aVar.a || this.b != j7aVar.b || !z) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Objects.hash(Boolean.valueOf(this.a), Boolean.valueOf(this.b), this.c);
    }
}
