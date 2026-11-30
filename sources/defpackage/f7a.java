package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class f7a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && f7a.class == obj.getClass()) {
                f7a f7aVar = (f7a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(f7aVar.c)) || Objects.equals(this.c, f7aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != f7aVar.a || this.b != f7aVar.b || !z) {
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
