package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class ala {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && ala.class == obj.getClass()) {
                ala alaVar = (ala) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(alaVar.c)) || Objects.equals(this.c, alaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != alaVar.a || this.b != alaVar.b || !z) {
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
