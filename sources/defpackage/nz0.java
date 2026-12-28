package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.k;
import org.telegram.ui.l;
public class nz0 {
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
    public qt0 K;
    public boolean L;
    public zwf a;
    public cx0 b;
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
    public wq w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            cx0 cx0Var = this.b;
            if (cx0Var != null) {
                cx0Var.destroy();
                this.b = null;
            }
            l lVar = this.J;
            if (lVar != null) {
                lVar.p();
            }
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return ki6.M0(2131742272, null);
            }
            return this.E;
        }
        zwf zwfVar = this.a;
        if (zwfVar == null) {
            return "";
        }
        if (zwfVar.g == 6) {
            return zwfVar.e;
        }
        return n6f.r(gj7.w1(zwfVar.a).b2(Long.valueOf(this.a.c)));
    }
}
