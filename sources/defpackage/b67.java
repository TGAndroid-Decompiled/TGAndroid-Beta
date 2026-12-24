package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class b67 {
    public f67 a;

    public b67(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    f67 f67Var = new f67(str, i, i2);
                    z95.b(i, i2, str);
                    this.a = f67Var;
                    return;
                }
                this.a = new f67(str, i, i2);
                return;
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
        if (!(obj instanceof b67)) {
            return false;
        }
        return this.a.equals(((b67) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
