package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
public final class slc {
    public static final hp9 n;
    public final Context a;
    public String b;
    public qlc c;
    public final hp9 d;
    public final boolean e;
    public final short f;
    public bk6 g;
    public final pvf h;
    public final ui3 i;
    public final pf3 j;
    public final ah3 k;
    public Looper l;
    public final zk0 m;

    static {
        xu4 xu4Var = uz5.b;
        Object[] objArr = {0, 90, 180, 270};
        ygf.a(4, objArr);
        n = uz5.o(4, objArr);
    }

    public slc(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = ulc.u;
        xu4 xu4Var = uz5.b;
        hp9 hp9Var = hp9.e;
        this.h = new pvf((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new pf3(new n51(applicationContext));
        this.k = new ah3((byte) 0);
        Looper B = ovc.B();
        this.l = B;
        this.g = new bk6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new zk0(context, false);
        }
        this.d = n;
    }

    public final ulc a() {
        jr jrVar;
        qlc qlcVar = this.c;
        if (qlcVar == null) {
            ?? obj = new Object();
            obj.a = -1;
            jrVar = obj;
        } else {
            jrVar = qlcVar.a();
        }
        String str = this.b;
        if (str != null) {
            jrVar.t(str);
        }
        qlc e = jrVar.e();
        this.c = e;
        String str2 = e.b;
        ah3 ah3Var = this.k;
        if (str2 != null) {
            nif.s(((l06) ah3Var.a).a(ns7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            nif.s(((l06) ah3Var.a).a(ns7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new ulc(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, ah3Var, this.l, this.m);
    }
}
