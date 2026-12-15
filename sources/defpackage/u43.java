package defpackage;

import android.content.Context;
public final class u43 implements z59 {
    public final byte a;
    public final pd3 b;

    public u43(pd3 pd3Var, byte b) {
        this.a = b;
        this.b = pd3Var;
    }

    @Override
    public final Object mo22get() {
        byte b = this.a;
        pd3 pd3Var = this.b;
        switch (b) {
            case 0:
                return new v37((Context) pd3Var.b, new Object(), new yhf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) pd3Var.b).getPackageName();
                if (packageName == null) {
                    xad.f("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
