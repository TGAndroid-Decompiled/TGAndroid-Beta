package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class mca {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && mca.class == obj.getClass()) {
                mca mcaVar = (mca) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(mcaVar.c)) || Objects.equals(this.c, mcaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != mcaVar.a || this.b != mcaVar.b || !z) {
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
