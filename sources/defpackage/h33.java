package defpackage;

import android.content.Context;
public final class h33 implements jz8 {
    public final byte a;
    public final js5 b;

    public h33(js5 js5Var, byte b) {
        this.a = b;
        this.b = js5Var;
    }

    @Override
    public final Object mo4get() {
        byte b = this.a;
        js5 js5Var = this.b;
        switch (b) {
            case 0:
                return new oz6((Context) js5Var.a, new Object(), new iaf((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) js5Var.a).getPackageName();
                if (packageName == null) {
                    w3d.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
