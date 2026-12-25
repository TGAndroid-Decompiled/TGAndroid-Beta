package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
public final class omc {
    public static final zp9 n;
    public final Context a;
    public String b;
    public mmc c;
    public final zp9 d;
    public final boolean e;
    public final short f;
    public il6 g;
    public final twf h;
    public final wj3 i;
    public final rg3 j;
    public final ci3 k;
    public Looper l;
    public final zl0 m;

    static {
        zv4 zv4Var = x06.b;
        Object[] objArr = {0, 90, 180, 270};
        fif.a(4, objArr);
        n = x06.o(4, objArr);
    }

    public omc(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = qmc.u;
        zv4 zv4Var = x06.b;
        zp9 zp9Var = zp9.e;
        this.h = new twf((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new rg3(new l61(applicationContext));
        this.k = new ci3((byte) 0);
        Looper B = swc.B();
        this.l = B;
        this.g = new il6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new zl0(context, false);
        }
        this.d = n;
    }

    public final qmc a() {
        js jsVar;
        mmc mmcVar = this.c;
        if (mmcVar == null) {
            ?? obj = new Object();
            obj.a = -1;
            jsVar = obj;
        } else {
            jsVar = mmcVar.a();
        }
        String str = this.b;
        if (str != null) {
            jsVar.t(str);
        }
        mmc e = jsVar.e();
        this.c = e;
        String str2 = e.b;
        ci3 ci3Var = this.k;
        if (str2 != null) {
            tjf.s(((o16) ci3Var.a).a(lt7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            tjf.s(((o16) ci3Var.a).a(lt7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new qmc(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ci3Var, this.l, this.m);
    }
}
