package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class cc7 {
    public gc7 a;

    public cc7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    gc7 gc7Var = new gc7(str, i, i2);
                    qf5.b(i, i2, str);
                    this.a = gc7Var;
                    return;
                }
                this.a = new gc7(str, i, i2);
                return;
            }
            wo6.j("packageName should be nonempty");
            throw null;
        }
        uod.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cc7)) {
            return false;
        }
        return this.a.equals(((cc7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
