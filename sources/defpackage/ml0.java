package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
public final class ml0 implements ldg {
    public final Context a;

    public ml0(Context context) {
        context.getClass();
        this.a = context;
    }

    public static int c(defpackage.qq4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ml0.c(qq4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    public final PackageInfo b(int i, String str) {
        return this.a.getPackageManager().getPackageInfo(str, i);
    }
}
