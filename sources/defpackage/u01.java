package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class u01 {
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
    public tu0 K;
    public boolean L;
    public ind a;
    public hy0 b;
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
    public lr w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            hy0 hy0Var = this.b;
            if (hy0Var != null) {
                hy0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return xo6.M0(2131742269, null);
            }
            return this.E;
        }
        ind indVar = this.a;
        if (indVar == null) {
            return "";
        }
        if (indVar.g == 6) {
            return indVar.e;
        }
        return uwc.r(pq7.v1(indVar.a).a2(Long.valueOf(this.a.c)));
    }
}
