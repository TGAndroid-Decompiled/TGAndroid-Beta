package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class j47 {
    public m47 a;

    public j47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new m47(str, i, i2);
                    return;
                } else {
                    this.a = new m47(str, i, i2);
                    return;
                }
            }
            jh6.j("packageName should be nonempty");
            throw null;
        }
        c9d.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j47)) {
            return false;
        }
        return this.a.equals(((j47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
