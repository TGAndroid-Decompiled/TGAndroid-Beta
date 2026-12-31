package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;
public class cz0 {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public String E;
    public Bitmap F;
    public boolean G;
    public String H;
    public float I;
    public l J;
    public ft0 K;
    public boolean L;
    public m8g a;
    public sw0 b;
    public k c;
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
    public yq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            sw0 sw0Var = this.b;
            if (sw0Var != null) {
                sw0Var.destroy();
                this.b = null;
            }
            l lVar = this.J;
            if (lVar != null) {
                lVar.p();
            }
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return rf6.M0(2131742235, null);
            }
            return this.E;
        }
        m8g m8gVar = this.a;
        if (m8gVar == null) {
            return "";
        }
        if (m8gVar.g == 6) {
            return m8gVar.e;
        }
        return iif.r(gg7.w1(m8gVar.a).b2(Long.valueOf(this.a.c)));
    }
}
