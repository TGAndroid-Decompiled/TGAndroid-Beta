package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class uz0 {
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
    public tt0 K;
    public boolean L;
    public tkd a;
    public ix0 b;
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
    public lq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            ix0 ix0Var = this.b;
            if (ix0Var != null) {
                ix0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return on6.M0(2131742345, null);
            }
            return this.E;
        }
        tkd tkdVar = this.a;
        if (tkdVar == null) {
            return "";
        }
        if (tkdVar.g == 6) {
            return tkdVar.e;
        }
        return muc.r(ep7.s1(tkdVar.a).X1(Long.valueOf(this.a.c)));
    }
}
