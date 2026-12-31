package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class h27 {
    public k27 a;

    public h27(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new k27(str, i, i2);
                    return;
                } else {
                    this.a = new k27(str, i, i2);
                    return;
                }
            }
            qf6.j("packageName should be nonempty");
            throw null;
        }
        scg.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h27)) {
            return false;
        }
        return this.a.equals(((h27) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
