package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class k47 {
    public o47 a;

    public k47(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    o47 o47Var = new o47(str, i, i2);
                    y85.b(i, i2, str);
                    this.a = o47Var;
                    return;
                }
                this.a = new o47(str, i, i2);
                return;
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
        if (!(obj instanceof k47)) {
            return false;
        }
        return this.a.equals(((k47) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
