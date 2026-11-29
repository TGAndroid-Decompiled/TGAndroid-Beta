package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class p07 {
    public t07 a;

    public p07(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    t07 t07Var = new t07(str, i, i2);
                    e55.b(i, i2, str);
                    this.a = t07Var;
                    return;
                }
                this.a = new t07(str, i, i2);
                return;
            }
            no5.i("packageName should be nonempty");
            throw null;
        }
        w3d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p07)) {
            return false;
        }
        return this.a.equals(((p07) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
