package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class j8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && j8a.class == obj.getClass()) {
                j8a j8aVar = (j8a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(j8aVar.c)) || Objects.equals(this.c, j8aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != j8aVar.a || this.b != j8aVar.b || !z) {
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
