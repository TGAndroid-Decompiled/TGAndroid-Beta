package defpackage;

import android.content.Context;
public final class k23 implements az8 {
    public final byte a;
    public final or5 b;

    public k23(or5 or5Var, byte b) {
        this.a = b;
        this.b = or5Var;
    }

    @Override
    public final Object mo24get() {
        byte b = this.a;
        or5 or5Var = this.b;
        switch (b) {
            case 0:
                return new vy6((Context) or5Var.a, new Object(), new w9f((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) or5Var.a).getPackageName();
                if (packageName == null) {
                    m6d.h("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
