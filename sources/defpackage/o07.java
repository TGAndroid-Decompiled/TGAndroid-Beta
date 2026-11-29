package defpackage;

import android.os.Build;
import android.text.TextUtils;
public final class o07 {
    public r07 a;

    public o07(String str, int i, int i2) {
        if (str != null) {
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 28) {
                    this.a = new r07(str, i, i2);
                    return;
                } else {
                    this.a = new r07(str, i, i2);
                    return;
                }
            }
            no5.i("packageName should be nonempty");
            throw null;
        }
        w3d.j("package shouldn't be null");
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o07)) {
            return false;
        }
        return this.a.equals(((o07) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
