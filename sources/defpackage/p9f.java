package defpackage;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.media3.effect.DefaultVideoFrameProcessor$Factory$Builder;
public final class p9f {
    public static final wd9 n;
    public final Context a;
    public String b;
    public n9f c;
    public final wd9 d;
    public final boolean e;
    public final short f;
    public pb6 g;
    public final hsi h;
    public final ef3 i;
    public final ac3 j;
    public final dig k;
    public Looper l;
    public final ml0 m;

    static {
        mp4 mp4Var = vr5.b;
        Object[] objArr = {0, 90, 180, 270};
        q5i.a(4, objArr);
        n = vr5.o(4, objArr);
    }

    public p9f(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f = r9f.u;
        mp4 mp4Var = vr5.b;
        wd9 wd9Var = wd9.e;
        this.h = new hsi((byte) 17);
        this.i = new DefaultVideoFrameProcessor$Factory$Builder().build();
        this.j = new ac3(new t41(applicationContext));
        this.k = new dig((byte) 28);
        Looper B = pjf.B();
        this.l = B;
        this.g = new pb6(B);
        if (Build.VERSION.SDK_INT >= 35) {
            this.e = true;
            this.m = new ml0(context, false);
        }
        this.d = n;
    }

    public final r9f a() {
        wr wrVar;
        n9f n9fVar = this.c;
        if (n9fVar == null) {
            ?? obj = new Object();
            obj.a = -1;
            wrVar = obj;
        } else {
            wrVar = n9fVar.a();
        }
        String str = this.b;
        if (str != null) {
            wrVar.t(str);
        }
        n9f e = wrVar.e();
        this.c = e;
        String str2 = e.b;
        dig digVar = this.k;
        if (str2 != null) {
            a7i.s(((ms5) digVar.a).a(rj7.h(str2)).contains(str2), "Unsupported sample MIME type %s", str2);
        }
        String str3 = this.c.c;
        if (str3 != null) {
            a7i.s(((ms5) digVar.a).a(rj7.h(str3)).contains(str3), "Unsupported sample MIME type %s", str3);
        }
        return new r9f(this.a, this.c, this.d, this.e, this.f, this.g, this.h, this.i, this.j, digVar, this.l, this.m);
    }
}
