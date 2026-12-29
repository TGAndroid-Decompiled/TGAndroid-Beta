package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class e67 {
    public h67 a;

    public e67(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new h67(str, i, i2);
                    return;
                } else {
                    this.a = new h67(str, i, i2);
                    return;
                }
            }
            ej6.j("packageName should be nonempty");
            throw null;
        }
        i3g.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e67)) {
            return false;
        }
        return this.a.equals(((e67) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
