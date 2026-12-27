package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class o01 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public o J;
    public ou0 K;
    public boolean L;
    public o6f a;
    public cy0 b;
    public m c;
    public Object d;
    public boolean e;
    public String f;
    public int g;
    public int h;
    public int i;
    public boolean j;
    public float k = Float.MAX_VALUE;
    public boolean l = true;
    public Bitmap m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public int r;
    public int s;
    public boolean t;
    public boolean u;
    public boolean v;
    public jr w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            cy0 cy0Var = this.b;
            if (cy0Var != null) {
                cy0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            mk4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return qo6.M0(2131742272, null);
            }
            return this.E;
        }
        o6f o6fVar = this.a;
        if (o6fVar == null) {
            return "";
        }
        if (o6fVar.g == 6) {
            return o6fVar.e;
        }
        return zfe.r(kq7.w1(o6fVar.a).b2(Long.valueOf(this.a.c)));
    }
}
