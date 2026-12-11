package defpackage;

import android.content.Context;
public final class h43 implements u49 {
    public final byte a;
    public final w64 b;

    public h43(w64 w64Var, byte b) {
        this.a = b;
        this.b = w64Var;
    }

    @Override
    public final Object mo8get() {
        byte b = this.a;
        w64 w64Var = this.b;
        switch (b) {
            case 0:
                return new x27((Context) w64Var.b, new Object(), new wff((byte) 28), false, (byte) 26);
            default:
                String packageName = ((Context) w64Var.b).getPackageName();
                if (packageName == null) {
                    t8d.i("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
        }
    }
}
