package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class bc7 {
    public ec7 a;

    public bc7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new ec7(str, i, i2);
                    return;
                } else {
                    this.a = new ec7(str, i, i2);
                    return;
                }
            }
            wo6.j("packageName should be nonempty");
            throw null;
        }
        uod.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bc7)) {
            return false;
        }
        return this.a.equals(((bc7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
