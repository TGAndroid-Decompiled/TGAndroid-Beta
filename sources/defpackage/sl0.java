package defpackage;

import android.content.Context;
import android.os.Build;
public final class sl0 implements ku6, v5g {
    public Context a;

    public sl0(Context context, boolean z) {
        this.a = context;
    }

    public static int d(defpackage.et4 r5) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sl0.d(et4):int");
    }

    @Override
    public final Object a() {
        return this.a;
    }

    @Override
    public final lu6 b(qq qqVar) {
        Context context;
        int i = Build.VERSION.SDK_INT;
        if (i >= 31 || ((context = this.a) != null && i >= 28 && context.getPackageManager().hasSystemFeature("com.amazon.hardware.tv_screen"))) {
            int h = xn7.h(((et4) qqVar.c).t);
            tgg.f("DMCodecAdapterFactory", "Creating an asynchronous MediaCodec adapter for track type ".concat(lbf.M(h)));
            cz czVar = new cz(new bz(h, (byte) 0), new bz(h, (byte) 1));
            czVar.b = true;
            return czVar.b(qqVar);
        }
        return new d5i((byte) 28).b(qqVar);
    }

    public final v73 c() {
        Context context = this.a;
        if (context != null) {
            ?? obj = new Object();
            obj.a = gt3.a(kfg.a);
            t9 t9Var = new t9(context);
            obj.b = t9Var;
            obj.c = gt3.a(new ey3(t9Var, new x33(t9Var, (byte) 0), (byte) 19));
            t9 t9Var2 = obj.b;
            obj.d = new x33(t9Var2, (byte) 1);
            e79 a = gt3.a(new ul9(obj.d, gt3.a(new cf3(t9Var2, (byte) 4)), false, (byte) 2));
            obj.e = a;
            yji yjiVar = new yji((byte) 26);
            t9 t9Var3 = obj.b;
            cc7 cc7Var = new cc7(t9Var3, a, yjiVar, (byte) 13);
            e79 e79Var = obj.a;
            e79 e79Var2 = obj.c;
            obj.f = gt3.a(new cc7(new vn2(e79Var, e79Var2, cc7Var, a, a, (byte) 4), new us2(t9Var3, e79Var2, a, cc7Var, e79Var, a, a), new zia(e79Var, a, cc7Var, a, (byte) 23), (byte) 21));
            return obj;
        }
        String canonicalName = Context.class.getCanonicalName();
        throw new IllegalStateException(canonicalName + " must be set");
    }
}
