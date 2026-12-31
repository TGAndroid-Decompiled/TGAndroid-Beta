package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class i27 {
    public m27 a;

    public i27(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    m27 m27Var = new m27(str, i, i2);
                    m85.b(i, i2, str);
                    this.a = m27Var;
                    return;
                }
                this.a = new m27(str, i, i2);
                return;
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
        if (!(obj instanceof i27)) {
            return false;
        }
        return this.a.equals(((i27) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
