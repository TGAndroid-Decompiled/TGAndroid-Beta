package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class qba {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && qba.class == obj.getClass()) {
                qba qbaVar = (qba) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(qbaVar.c)) || Objects.equals(this.c, qbaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != qbaVar.a || this.b != qbaVar.b || !z) {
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
