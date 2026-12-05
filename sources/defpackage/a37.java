package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class a37 {
    public e37 a;

    public a37(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    e37 e37Var = new e37(str, i, i2);
                    n75.b(i, i2, str);
                    this.a = e37Var;
                    return;
                }
                this.a = new e37(str, i, i2);
                return;
            }
            zf6.i("packageName should be nonempty");
            throw null;
        }
        b8d.i("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a37)) {
            return false;
        }
        return this.a.equals(((a37) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
