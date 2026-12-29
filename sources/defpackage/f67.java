package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class f67 {
    public j67 a;

    public f67(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    j67 j67Var = new j67(str, i, i2);
                    gb5.b(i, i2, str);
                    this.a = j67Var;
                    return;
                }
                this.a = new j67(str, i, i2);
                return;
            }
            ej6.j("packageName should be nonempty");
            throw null;
        }
        i3g.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f67)) {
            return false;
        }
        return this.a.equals(((f67) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
