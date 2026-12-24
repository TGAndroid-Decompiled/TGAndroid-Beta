package defpackage;

import android.content.Context;
public final class c73 implements me9 {
    public final byte a;
    public final v9 b;

    public c73(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new b73((Context) v9Var.a, new Object(), new vrf((byte) 29), (byte) 0);
            default:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName == null) {
                    uod.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
