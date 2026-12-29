package defpackage;

import android.os.Build;
public final class oz extends j4g {
    public final byte M;
    public final Object N;

    public oz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final b4g b(b4g b4gVar) {
        r3g n3gVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (b4gVar != null && !((xz) obj).i(b4gVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        n3gVar = new q3g(b4gVar);
                    } else if (i >= 30) {
                        n3gVar = new p3g(b4gVar);
                    } else if (i >= 29) {
                        n3gVar = new o3g(b4gVar);
                    } else {
                        n3gVar = new n3g(b4gVar);
                    }
                    n3gVar.c(8, ex5.e);
                    return n3gVar.b();
                }
                return b4gVar;
            default:
                return ((yv1) obj).a7(b4gVar);
        }
    }
}
