package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class s47 {
    public v47 a;

    public s47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new v47(str, i, i2);
                    return;
                } else {
                    this.a = new v47(str, i, i2);
                    return;
                }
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
        if (!(obj instanceof s47)) {
            return false;
        }
        return this.a.equals(((s47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
