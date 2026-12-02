package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class o27 {
    public r27 a;

    public o27(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new r27(str, i, i2);
                    return;
                } else {
                    this.a = new r27(str, i, i2);
                    return;
                }
            }
            of6.i("packageName should be nonempty");
            throw null;
        }
        h7d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o27)) {
            return false;
        }
        return this.a.equals(((o27) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
