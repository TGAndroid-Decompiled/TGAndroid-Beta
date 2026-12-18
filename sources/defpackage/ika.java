package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class ika {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && ika.class == obj.getClass()) {
                ika ikaVar = (ika) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(ikaVar.c)) || Objects.equals(this.c, ikaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != ikaVar.a || this.b != ikaVar.b || !z) {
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
