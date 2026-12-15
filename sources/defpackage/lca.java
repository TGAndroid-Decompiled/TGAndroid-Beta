package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class lca {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && lca.class == obj.getClass()) {
                lca lcaVar = (lca) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(lcaVar.c)) || Objects.equals(this.c, lcaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != lcaVar.a || this.b != lcaVar.b || !z) {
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
