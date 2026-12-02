package defpackage;

import android.os.Looper;
public final class hnd {
    public static final ji6 c = new ji6("MediaRouterOPTListener", null);
    public final jpd a;
    public final le9 b;

    public hnd(jpd jpdVar) {
        v2f.h(jpdVar);
        this.a = jpdVar;
        this.b = new le9(Looper.getMainLooper(), (byte) 3);
    }
}
