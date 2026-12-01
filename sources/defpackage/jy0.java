package defpackage;

import android.graphics.Bitmap;
import android.text.TextUtils;
import org.telegram.ui.m;
import org.telegram.ui.o;
public class jy0 {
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
    public is0 K;
    public boolean L;
    public x4d a;
    public yv0 b;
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
    public jp w;
    public String x;
    public boolean y;
    public boolean z;

    public final void a() {
        try {
            yv0 yv0Var = this.b;
            if (yv0Var != null) {
                yv0Var.destroy();
                this.b = null;
            }
            o oVar = this.J;
            if (oVar != null) {
                oVar.p();
            }
        } catch (Exception e) {
            ae4.g(e, true);
        }
    }

    public String b() {
        if (this.J != null) {
            if (TextUtils.isEmpty(this.E)) {
                return ve6.M0(2131742476, null);
            }
            return this.E;
        }
        x4d x4dVar = this.a;
        if (x4dVar == null) {
            return "";
        }
        if (x4dVar.g == 6) {
            return x4dVar.e;
        }
        return ogc.r(fg7.s1(x4dVar.a).X1(Long.valueOf(this.a.c)));
    }
}
