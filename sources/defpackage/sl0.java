package defpackage;

import android.content.Context;
import android.os.Build;
public final class sl0 implements dt6, b2g {
    public Context a;

    public sl0(Context context, boolean z) {
        this.a = context;
    }

    public static int d(defpackage.dt4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl0.d(dt4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    @Override
    public final et6 b(qq qqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = sm7.h(((dt4) qqVar.c).t);
            cdg.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(t7f.M(h)));
            cz czVar = new cz(new bz(h, (byte) 0), new bz(h, (byte) 1));
            czVar.b = true;
            return czVar.b(qqVar);
        }
        return new k1i((byte) 28).b(qqVar);
    }

    public final u73 c() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = ft3.a(zbg.a);
            t9 t9Var = new t9(context);
            obj.b = t9Var;
            obj.c = ft3.a(new dy3(t9Var, new w33(t9Var, (byte) 0), (byte) 19));
            t9 t9Var2 = obj.b;
            obj.d = new w33(t9Var2, (byte) 1);
            m59 a = ft3.a(new ck9(obj.d, ft3.a(new bf3(t9Var2, (byte) 4)), false, (byte) 2));
            obj.e = a;
            egi egiVar = new egi((byte) 26);
            t9 t9Var3 = obj.b;
            wa7 wa7Var = new wa7(t9Var3, a, egiVar, (byte) 13);
            m59 m59Var = obj.a;
            m59 m59Var2 = obj.c;
            obj.f = ft3.a(new wa7(new un2(m59Var, m59Var2, wa7Var, a, a, (byte) 4), new ts2(t9Var3, m59Var2, a, wa7Var, m59Var, a, a), new fha(m59Var, a, wa7Var, a, (byte) 23), (byte) 21));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
