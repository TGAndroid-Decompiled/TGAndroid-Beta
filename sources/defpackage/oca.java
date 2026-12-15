package defpackage;

import android.text.TextUtils;
import j$.util.Objects;
public final class oca {
    public boolean a = true;
    public boolean b;
    public String c;

    public final boolean equals(Object obj) {
        boolean z;
        if (this != obj) {
            if (obj != null && oca.class == obj.getClass()) {
                oca ocaVar = (oca) obj;
                if ((TextUtils.isEmpty(this.c) && TextUtils.isEmpty(ocaVar.c)) || Objects.equals(this.c, ocaVar.c)) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.a != ocaVar.a || this.b != ocaVar.b || !z) {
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
