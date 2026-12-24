package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class kea {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && kea.class == obj.getClass()) {
                kea keaVar = (kea) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(keaVar.c)) || Objects.equals(this.c, keaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != keaVar.a || this.b != keaVar.b || !z) {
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
