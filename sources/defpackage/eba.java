package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class eba {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && eba.class == obj.getClass()) {
                eba ebaVar = (eba) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(ebaVar.c)) || Objects.equals(this.c, ebaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != ebaVar.a || this.b != ebaVar.b || !z) {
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
