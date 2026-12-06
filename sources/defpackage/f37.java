package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class f37 {
    public i37 a;

    public f37(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new i37(str, i, i2);
                    return;
                } else {
                    this.a = new i37(str, i, i2);
                    return;
                }
            }
            eg6.i("packageName should be nonempty");
            throw null;
        }
        i8d.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f37)) {
            return false;
        }
        return this.a.equals(((f37) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
