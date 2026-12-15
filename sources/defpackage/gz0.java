package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class gz0 {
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
    public ft0 K;
    public boolean L;
    public z9d a;
    public uw0 b;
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
    public kq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            uw0 uw0Var = this.b;
            if (uw0Var != null) {
                uw0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return fi6.M0(2131742383, null);
            }
            return this.E;
        }
        z9d z9dVar = this.a;
        if (z9dVar == null) {
            return "";
        }
        if (z9dVar.g == 6) {
            return z9dVar.e;
        }
        return klc.r(ij7.s1(z9dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
