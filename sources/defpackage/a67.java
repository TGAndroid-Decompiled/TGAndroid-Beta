package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class a67 {
    public d67 a;

    public a67(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new d67(str, i, i2);
                    return;
                } else {
                    this.a = new d67(str, i, i2);
                    return;
                }
            }
            vi6.i("packageName should be nonempty");
            throw null;
        }
        hed.f("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a67)) {
            return false;
        }
        return this.a.equals(((a67) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
