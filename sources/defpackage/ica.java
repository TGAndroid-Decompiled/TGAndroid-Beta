package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class ica {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && ica.class == obj.getClass()) {
                ica icaVar = (ica) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(icaVar.c)) || Objects.equals(this.c, icaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != icaVar.a || this.b != icaVar.b || !z) {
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
