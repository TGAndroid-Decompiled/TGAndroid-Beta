package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class p27 {
    public t27 a;

    public p27(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    t27 t27Var = new t27(str, i, i2);
                    e75.b(i, i2, str);
                    this.a = t27Var;
                    return;
                }
                this.a = new t27(str, i, i2);
                return;
            }
            of6.i("packageName should be nonempty");
            throw null;
        }
        h7d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p27)) {
            return false;
        }
        return this.a.equals(((p27) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
