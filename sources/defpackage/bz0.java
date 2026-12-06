package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class bz0 {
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
    public at0 K;
    public boolean L;
    public t7d a;
    public qw0 b;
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
    public cq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            qw0 qw0Var = this.b;
            if (qw0Var != null) {
                qw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return fg6.M0(2131742426, null);
            }
            return this.E;
        }
        t7d t7dVar = this.a;
        if (t7dVar == null) {
            return "";
        }
        if (t7dVar.g == 6) {
            return t7dVar.e;
        }
        return ijc.r(qh7.s1(t7dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
