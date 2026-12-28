package defpackage;

import android.os.Build;
public final class oz extends o0g {
    public final byte M;
    public final Object N;

    public oz(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final g0g b(g0g g0gVar) {
        wzf szfVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (g0gVar != null && !((xz) obj).i(g0gVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        szfVar = new vzf(g0gVar);
                    } else if (i >= 30) {
                        szfVar = new uzf(g0gVar);
                    } else if (i >= 29) {
                        szfVar = new tzf(g0gVar);
                    } else {
                        szfVar = new szf(g0gVar);
                    }
                    szfVar.c(8, dx5.e);
                    return szfVar.b();
                }
                return g0gVar;
            default:
                return ((yv1) obj).a7(g0gVar);
        }
    }
}
