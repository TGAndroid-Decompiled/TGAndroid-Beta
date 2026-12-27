package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class sla {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && sla.class == obj.getClass()) {
                sla slaVar = (sla) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(slaVar.c)) || Objects.equals(this.c, slaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != slaVar.a || this.b != slaVar.b || !z) {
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
