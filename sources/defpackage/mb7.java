package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class mb7 {
    public pb7 a;

    public mb7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new pb7(str, i, i2);
                    return;
                } else {
                    this.a = new pb7(str, i, i2);
                    return;
                }
            }
            to6.k("packageName should be nonempty");
            throw null;
        }
        pod.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mb7)) {
            return false;
        }
        return this.a.equals(((mb7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
