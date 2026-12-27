package defpackage;

import android.os.Build;
public final class d00 extends eaf {
    public final byte M;
    public final Object N;

    public d00(Object obj, Runnable runnable, byte b) {
        super(runnable);
        this.M = b;
        this.N = obj;
    }

    @Override
    public final w9f b(w9f w9fVar) {
        m9f i9fVar;
        byte b = this.M;
        Object obj = this.N;
        switch (b) {
            case 0:
                if (w9fVar != null && !((m00) obj).i(w9fVar)) {
                    int i = Build.VERSION.SDK_INT;
                    if (i >= 34) {
                        i9fVar = new l9f(w9fVar);
                    } else if (i >= 30) {
                        i9fVar = new k9f(w9fVar);
                    } else if (i >= 29) {
                        i9fVar = new j9f(w9fVar);
                    } else {
                        i9fVar = new i9f(w9fVar);
                    }
                    i9fVar.c(8, t26.e);
                    return i9fVar.b();
                }
                return w9fVar;
            default:
                return ((rx1) obj).a7(w9fVar);
        }
    }
}
