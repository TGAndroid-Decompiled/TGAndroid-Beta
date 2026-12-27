package defpackage;

import android.content.Context;
import android.os.Build;
public final class qa3 implements b07 {
    public Context a;

    public final ra3 a() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = hw3.a(ilf.a);
            v9 v9Var = new v9(context);
            obj.b = v9Var;
            obj.c = hw3.a(new ti4(v9Var, new u63(v9Var, (byte) 0), (byte) 14));
            v9 v9Var2 = obj.b;
            obj.d = new u63(v9Var2, (byte) 2);
            je9 a = hw3.a(new ti4(obj.d, hw3.a(new u63(v9Var2, (byte) 1)), (byte) 26));
            obj.e = a;
            bbh bbhVar = new bbh((byte) 26);
            v9 v9Var3 = obj.b;
            sh8 sh8Var = new sh8(v9Var3, a, bbhVar, false, (byte) 9);
            je9 je9Var = obj.a;
            je9 je9Var2 = obj.c;
            obj.f = hw3.a(new sh8(new jq2(je9Var, je9Var2, sh8Var, a, a, (byte) 4), new iv2(v9Var3, je9Var2, a, sh8Var, je9Var, a, a), new t5f(je9Var, a, sh8Var, a, (byte) 21), false, (byte) 17));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }

    @Override
    public final c07 b(dr drVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = vt7.h(((cx4) drVar.c).t);
            rmf.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(ghe.M(h)));
            rz rzVar = new rz(new qz(h, (byte) 0), new qz(h, (byte) 1));
            rzVar.b = true;
            return rzVar.b(drVar);
        }
        return new Object().b(drVar);
    }
}
