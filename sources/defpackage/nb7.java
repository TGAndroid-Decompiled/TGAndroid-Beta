package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class nb7 {
    public rb7 a;

    public nb7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    rb7 rb7Var = new rb7(str, i, i2);
                    mf5.b(i, i2, str);
                    this.a = rb7Var;
                    return;
                }
                this.a = new rb7(str, i, i2);
                return;
            }
            to6.k("packageName should be nonempty");
            throw null;
        }
        pod.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nb7)) {
            return false;
        }
        return this.a.equals(((nb7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
