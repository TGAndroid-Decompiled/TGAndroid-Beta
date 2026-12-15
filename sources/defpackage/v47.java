package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class v47 {
    public y47 a;

    public v47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new y47(str, i, i2);
                    return;
                } else {
                    this.a = new y47(str, i, i2);
                    return;
                }
            }
            gi6.j("packageName should be nonempty");
            throw null;
        }
        xad.f("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v47)) {
            return false;
        }
        return this.a.equals(((v47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
