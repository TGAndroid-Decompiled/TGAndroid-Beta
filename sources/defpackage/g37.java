package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class g37 {
    public k37 a;

    public g37(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    k37 k37Var = new k37(str, i, i2);
                    t75.b(i, i2, str);
                    this.a = k37Var;
                    return;
                }
                this.a = new k37(str, i, i2);
                return;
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
        if (!(obj instanceof g37)) {
            return false;
        }
        return this.a.equals(((g37) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
