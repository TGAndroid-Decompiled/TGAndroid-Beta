package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class oa7 {
    public ra7 a;

    public oa7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new ra7(str, i, i2);
                    return;
                } else {
                    this.a = new ra7(str, i, i2);
                    return;
                }
            }
            nn6.k("packageName should be nonempty");
            throw null;
        }
        ild.c("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oa7)) {
            return false;
        }
        return this.a.equals(((oa7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
