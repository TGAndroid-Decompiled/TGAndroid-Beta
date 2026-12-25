package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class t01 {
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
    public su0 K;
    public boolean L;
    public amd a;
    public gy0 b;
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
            gy0 gy0Var = this.b;
            if (gy0Var != null) {
                gy0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return uo6.M0(2131742272, null);
            }
            return this.E;
        }
        amd amdVar = this.a;
        if (amdVar == null) {
            return "";
        }
        if (amdVar.g == 6) {
            return amdVar.e;
        }
        return lvc.r(cq7.w1(amdVar.a).b2(Long.valueOf(this.a.c)));
    }
}
