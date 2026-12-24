package defpackage;

import android.content.Context;
public final class q43 implements w79 {
    public final byte a;
    public final lx5 b;

    public q43(lx5 lx5Var, byte b) {
        this.a = b;
        this.b = lx5Var;
    }

    @Override
    public final Object mo8get() {
        byte b = this.a;
        lx5 lx5Var = this.b;
        switch (b) {
            case 0:
                return new b57((Context) lx5Var.a, new Object(), new klf((byte) 28), false, (byte) 27);
            default:
                String packageName = ((Context) lx5Var.a).getPackageName();
                if (packageName == null) {
                    hed.f("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
