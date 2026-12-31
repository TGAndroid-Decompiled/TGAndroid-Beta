package defpackage;

import android.content.Context;
import android.os.Build;
public final class f63 implements nq6 {
    public Context a;

    @Override
    public final oq6 a(sq sqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = rj7.h(((qq4) sqVar.c).t);
            log.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(pjf.M(h)));
            yy yyVar = new yy(new xy(h, (byte) 0), new xy(h, (byte) 1));
            yyVar.b = true;
            return yyVar.a(sqVar);
        }
        return new wii((byte) 28).a(sqVar);
    }

    public final g63 b() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = qr3.a(zmg.a);
            xt5 xt5Var = new xt5(context);
            obj.b = xt5Var;
            obj.c = qr3.a(new oj3(xt5Var, new j23(xt5Var, (byte) 0), false, (byte) 21));
            xt5 xt5Var2 = obj.b;
            obj.d = new j23(xt5Var2, (byte) 1);
            w19 a = qr3.a(new k49(obj.d, qr3.a(new bn3(xt5Var2, (byte) 2)), (byte) 5));
            obj.e = a;
            hsi hsiVar = new hsi((byte) 26);
            xt5 xt5Var3 = obj.b;
            c27 c27Var = new c27(xt5Var3, a, hsiVar, false, (byte) 16);
            w19 w19Var = obj.a;
            w19 w19Var2 = obj.c;
            obj.f = qr3.a(new c27(new hm2(w19Var, w19Var2, c27Var, a, a, (byte) 4), new er2(xt5Var3, w19Var2, a, c27Var, w19Var, a, a), new r7g(w19Var, a, c27Var, a, false), false, (byte) 25));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
