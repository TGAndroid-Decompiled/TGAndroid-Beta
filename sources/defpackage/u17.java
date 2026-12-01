package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class u17 {
    public x17 a;

    public u17(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new x17(str, i, i2);
                    return;
                } else {
                    this.a = new x17(str, i, i2);
                    return;
                }
            }
            te6.i("packageName should be nonempty");
            throw null;
        }
        u5d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u17)) {
            return false;
        }
        return this.a.equals(((u17) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
