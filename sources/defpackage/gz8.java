package defpackage;

import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import org.telegram.tgnet.TLRPC;
public final class gz8 {
    public final long a;
    public final TLRPC.Document b;
    public final long c;
    public final int d;
    public final String e;
    public final TLRPC.Document f;
    public y2b g;
    public RadialGradient i;
    public Paint j;
    public vy4 k;
    public en l;
    public un m;
    public final a61 o;
    public float p;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public fy8 v;
    public hy8 w;
    public iy8 x;
    public boolean y;
    public final iz8 z;
    public int h = -1;
    public final RectF n = new RectF();

    public gz8(iz8 iz8Var, nxc nxcVar) {
        long j;
        TLRPC.Document document;
        this.z = iz8Var;
        this.o = new a61(iz8Var);
        this.a = nxcVar.id;
        TLRPC.Document b = roe.b(nxcVar);
        this.b = b;
        if (b == null) {
            j = 0;
        } else {
            j = b.id;
        }
        this.c = j;
        this.d = ((twc) l0b.i(nxcVar.attributes, twc.class)).center_color | (-16777216);
        this.e = nxcVar.slug;
        zwc zwcVar = (zwc) l0b.i(nxcVar.attributes, zwc.class);
        if (zwcVar == null) {
            document = null;
        } else {
            document = zwcVar.document;
        }
        this.f = document;
        this.g = new y2b(1, 6);
        float M = pm.M(36.0f);
        float f = (-M) / 2.0f;
        float f2 = M / 2.0f;
        this.g.c.set(f, f, f2, f2);
    }
}
