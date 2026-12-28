package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
public final class cye {
    public static final oh9 n;
    public final Context a;
    public String b;
    public aye c;
    public final oh9 d;
    public final boolean e;
    public final short f;
    public ze6 g;
    public final chi h;
    public final ug3 i;
    public final od3 j;
    public final bf3 k;
    public Looper l;
    public final cl0 m;

    static {
        xr4 xr4Var = dv5.b;
        Object[] objArr = {0, 90, 180, 270};
        oth.a(4, objArr);
        n = dv5.o(4, objArr);
    }

    public cye(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = eye.u;
        xr4 xr4Var = dv5.b;
        oh9 oh9Var = oh9.e;
        this.h = new chi((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new od3(new e51(applicationContext));
        this.k = new bf3((byte) 0);
        Looper B = t7f.B();
        this.l = B;
        this.g = new ze6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new cl0(context, false);
        }
        this.d = n;
    }

    public final eye a() {
        ur urVar;
        aye ayeVar = this.c;
        if (ayeVar == null) {
            ?? obj = new Object();
            obj.a = -1;
            urVar = obj;
        } else {
            urVar = ayeVar.a();
        }
        String str = this.b;
        if (str != null) {
            urVar.t(str);
        }
        aye e = urVar.e();
        this.c = e;
        String str2 = e.b;
        bf3 bf3Var = this.k;
        if (str2 != null) {
            evh.s(((uv5) bf3Var.b).a(sm7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            evh.s(((uv5) bf3Var.b).a(sm7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new eye(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, bf3Var, this.l, this.m);
    }
}
