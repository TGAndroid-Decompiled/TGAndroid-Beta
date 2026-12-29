package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
public final class f1f {
    public static final gj9 n;
    public final Context a;
    public String b;
    public d1f c;
    public final gj9 d;
    public final boolean e;
    public final short f;
    public df6 g;
    public final wki h;
    public final vg3 i;
    public final pd3 j;
    public final cf3 k;
    public Looper l;
    public final cl0 m;

    static {
        yr4 yr4Var = fv5.b;
        Object[] objArr = {0, 90, 180, 270};
        fxh.a(4, objArr);
        n = fv5.o(4, objArr);
    }

    public f1f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = h1f.u;
        yr4 yr4Var = fv5.b;
        gj9 gj9Var = gj9.e;
        this.h = new wki((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new pd3(new f51(applicationContext));
        this.k = new cf3((byte) 0);
        Looper B = lbf.B();
        this.l = B;
        this.g = new df6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new cl0(context, false);
        }
        this.d = n;
    }

    public final h1f a() {
        ur urVar;
        d1f d1fVar = this.c;
        if (d1fVar == null) {
            ?? obj = new Object();
            obj.a = -1;
            urVar = obj;
        } else {
            urVar = d1fVar.a();
        }
        String str = this.b;
        if (str != null) {
            urVar.t(str);
        }
        d1f e = urVar.e();
        this.c = e;
        String str2 = e.b;
        cf3 cf3Var = this.k;
        if (str2 != null) {
            wyh.s(((wv5) cf3Var.b).a(xn7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            wyh.s(((wv5) cf3Var.b).a(xn7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new h1f(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, cf3Var, this.l, this.m);
    }
}
