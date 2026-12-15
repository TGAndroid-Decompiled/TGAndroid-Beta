package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class t47 {
    public x47 a;

    public t47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    x47 x47Var = new x47(str, i, i2);
                    o95.b(i, i2, str);
                    this.a = x47Var;
                    return;
                }
                this.a = new x47(str, i, i2);
                return;
            }
            ei6.j("packageName should be nonempty");
            throw null;
        }
        oad.f("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t47)) {
            return false;
        }
        return this.a.equals(((t47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
