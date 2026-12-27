package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class tb7 {
    public wb7 a;

    public tb7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new wb7(str, i, i2);
                    return;
                } else {
                    this.a = new wb7(str, i, i2);
                    return;
                }
            }
            po6.j("packageName should be nonempty");
            throw null;
        }
        yaf.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tb7)) {
            return false;
        }
        return this.a.equals(((tb7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
