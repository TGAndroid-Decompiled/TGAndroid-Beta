package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class f8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && f8a.class == obj.getClass()) {
                f8a f8aVar = (f8a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(f8aVar.c)) || Objects.equals(this.c, f8aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != f8aVar.a || this.b != f8aVar.b || !z) {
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
