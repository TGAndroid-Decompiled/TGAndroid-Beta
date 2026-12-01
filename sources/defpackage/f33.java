package defpackage;

import android.content.Context;
public final class f33 implements n19 {
    public final byte a;
    public final ot5 b;

    public f33(ot5 ot5Var, byte b) {
        this.a = b;
        this.b = ot5Var;
    }

    @Override
    public final Object mo14get() {
        byte b = this.a;
        ot5 ot5Var = this.b;
        switch (b) {
            case 0:
                return new u07((Context) ot5Var.a, new Object(), new rcf((byte) 28), false, (byte) 26);
            case 1:
                String packageName = ((Context) ot5Var.a).getPackageName();
                if (packageName == null) {
                    u5d.j("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
            default:
                return new bz9(bz9.d, (Context) ot5Var.a, "com.google.android.datatransport.events");
        }
    }
}
