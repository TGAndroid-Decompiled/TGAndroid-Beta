package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class lba {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && lba.class == obj.getClass()) {
                lba lbaVar = (lba) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(lbaVar.c)) || Objects.equals(this.c, lbaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != lbaVar.a || this.b != lbaVar.b || !z) {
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
