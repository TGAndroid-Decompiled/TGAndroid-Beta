package defpackage;

import android.content.Context;
public final class l23 implements j09 {
    public final byte a;
    public final rs5 b;

    public l23(rs5 rs5Var, byte b) {
        this.a = b;
        this.b = rs5Var;
    }

    @Override
    public final Object mo8get() {
        byte b = this.a;
        rs5 rs5Var = this.b;
        switch (b) {
            case 0:
                return new wz6((Context) rs5Var.a, new Object(), new obf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) rs5Var.a).getPackageName();
                if (packageName == null) {
                    p4d.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
