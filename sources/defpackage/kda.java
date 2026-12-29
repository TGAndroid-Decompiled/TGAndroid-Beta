package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class kda {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && kda.class == obj.getClass()) {
                kda kdaVar = (kda) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(kdaVar.c)) || Objects.equals(this.c, kdaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != kdaVar.a || this.b != kdaVar.b || !z) {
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
