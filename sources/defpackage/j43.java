package defpackage;

import android.content.Context;
public final class j43 implements f59 {
    public final byte a;
    public final u9 b;

    public j43(u9 u9Var, byte b) {
        this.a = b;
        this.b = u9Var;
    }

    @Override
    public final Object mo9get() {
        byte b = this.a;
        u9 u9Var = this.b;
        switch (b) {
            case 0:
                return new j37((Context) u9Var.a, new Object(), new egf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) u9Var.a).getPackageName();
                if (packageName == null) {
                    c9d.i("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
