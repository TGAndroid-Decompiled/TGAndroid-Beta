package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class pa7 {
    public ta7 a;

    public pa7(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    ta7 ta7Var = new ta7(str, i, i2);
                    he5.b(i, i2, str);
                    this.a = ta7Var;
                    return;
                }
                this.a = new ta7(str, i, i2);
                return;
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
        if (!(obj instanceof pa7)) {
            return false;
        }
        return this.a.equals(((pa7) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
