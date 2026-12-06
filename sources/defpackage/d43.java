package defpackage;

import android.content.Context;
public final class d43 implements u39 {
    public final byte a;
    public final ad3 b;

    public d43(ad3 ad3Var, byte b) {
        this.a = b;
        this.b = ad3Var;
    }

    @Override
    public final Object mo0get() {
        byte b = this.a;
        ad3 ad3Var = this.b;
        switch (b) {
            case 0:
                return new f27((Context) ad3Var.b, new Object(), new lff((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) ad3Var.b).getPackageName();
                if (packageName == null) {
                    i8d.i("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
