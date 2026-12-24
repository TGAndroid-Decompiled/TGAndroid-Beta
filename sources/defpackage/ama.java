package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class ama {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && ama.class == obj.getClass()) {
                ama amaVar = (ama) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(amaVar.c)) || Objects.equals(this.c, amaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != amaVar.a || this.b != amaVar.b || !z) {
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
