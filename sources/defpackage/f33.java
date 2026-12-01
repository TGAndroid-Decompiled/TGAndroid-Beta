package defpackage;

import android.content.Context;
public final class f33 implements m19 {
    public final byte a;
    public final pt5 b;

    public f33(pt5 pt5Var, byte b) {
        this.a = b;
        this.b = pt5Var;
    }

    @Override
    public final Object mo15get() {
        byte b = this.a;
        pt5 pt5Var = this.b;
        switch (b) {
            case 0:
                return new v07((Context) pt5Var.a, new Object(), new qcf((byte) 28), false, (byte) 26);
            case 1:
                String packageName = ((Context) pt5Var.a).getPackageName();
                if (packageName == null) {
                    s5d.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
            default:
                return new az9(az9.d, (Context) pt5Var.a, "com.google.android.datatransport.events");
        }
    }
}
