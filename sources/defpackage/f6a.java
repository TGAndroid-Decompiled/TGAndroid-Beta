package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class f6a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && f6a.class == obj.getClass()) {
                f6a f6aVar = (f6a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(f6aVar.c)) || Objects.equals(this.c, f6aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != f6aVar.a || this.b != f6aVar.b || !z) {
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
