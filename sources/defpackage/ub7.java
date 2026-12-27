package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class ub7 {
    public yb7 a;

    public ub7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    yb7 yb7Var = new yb7(str, i, i2);
                    if5.b(i, i2, str);
                    this.a = yb7Var;
                    return;
                }
                this.a = new yb7(str, i, i2);
                return;
            }
            po6.j("packageName should be nonempty");
            throw null;
        }
        yaf.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub7)) {
            return false;
        }
        return this.a.equals(((ub7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
