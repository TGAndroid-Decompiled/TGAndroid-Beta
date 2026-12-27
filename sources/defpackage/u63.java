package defpackage;

import android.content.Context;
public final class u63 implements je9 {
    public final byte a;
    public final v9 b;

    public u63(v9 v9Var, byte b) {
        this.a = b;
        this.b = v9Var;
    }

    @Override
    public final Object mo11get() {
        byte b = this.a;
        v9 v9Var = this.b;
        switch (b) {
            case 0:
                return new t63((Context) v9Var.a, new Object(), new bbh((byte) 29), (byte) 0);
            case 1:
                String packageName = ((Context) v9Var.a).getPackageName();
                if (packageName == null) {
                    yaf.i("Cannot return null from a non-@Nullable @Provides method");
                    return null;
                }
                return packageName;
            default:
                return new dca(dca.d, (Context) v9Var.a, "com.google.android.datatransport.events");
        }
    }
}
