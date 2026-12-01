package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class i8a {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && i8a.class == obj.getClass()) {
                i8a i8aVar = (i8a) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(i8aVar.c)) || Objects.equals(this.c, i8aVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != i8aVar.a || this.b != i8aVar.b || !z) {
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
