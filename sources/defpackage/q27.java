package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class q27 {
    public u27 a;

    public q27(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    u27 u27Var = new u27(str, i, i2);
                    f75.b(i, i2, str);
                    this.a = u27Var;
                    return;
                }
                this.a = new u27(str, i, i2);
                return;
            }
            pf6.i("packageName should be nonempty");
            throw null;
        }
        h7d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q27)) {
            return false;
        }
        return this.a.equals(((q27) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
