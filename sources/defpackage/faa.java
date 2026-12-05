package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class faa {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && faa.class == obj.getClass()) {
                faa faaVar = (faa) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(faaVar.c)) || Objects.equals(this.c, faaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != faaVar.a || this.b != faaVar.b || !z) {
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
