package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class v17 {
    public z17 a;

    public v17(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    z17 z17Var = new z17(str, i, i2);
                    j65.b(i, i2, str);
                    this.a = z17Var;
                    return;
                }
                this.a = new z17(str, i, i2);
                return;
            }
            te6.j("packageName should be nonempty");
            throw null;
        }
        p5d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v17)) {
            return false;
        }
        return this.a.equals(((v17) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
