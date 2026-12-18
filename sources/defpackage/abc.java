package defpackage;

import android.graphics.RectF;
import java.util.ArrayList;
public final class abc {
    public int a;
    public boolean b;
    public dbc c;
    public String d;
    public long e;
    public long f;
    public float g;
    public float h;
    public float i;
    public final RectF j = new RectF();
    public final hn k;
    public final fbc l;

    public abc(fbc fbcVar) {
        this.l = fbcVar;
        this.k = new hn(360L, fbcVar, i83.h);
    }

    public final void a(boolean z) {
        fbc fbcVar = this.l;
        if (fbcVar.getMeasuredWidth() > 0) {
            dbc dbcVar = this.c;
            if (dbcVar != null) {
                if (z) {
                    dbcVar.a();
                    this.c = null;
                } else {
                    return;
                }
            }
            Long l = null;
            boolean z2 = this.b;
            String str = this.d;
            int i = fbcVar.z1;
            int i2 = fbcVar.C1;
            int i3 = (i - i2) - i2;
            int M = cm.M(38.0f);
            long j = this.e;
            if (j > 2) {
                l = Long.valueOf(j);
            }
            this.c = new dbc(fbcVar, z2, str, i3, M, l, fbcVar.getMaxScrollDuration(), fbcVar.d1, fbcVar.e1, new stb(this, (byte) 18));
        }
    }

    public final void b() {
        fbc fbcVar = this.l;
        ArrayList arrayList = fbcVar.r;
        int i = this.a;
        if (i >= 0 && i < arrayList.size()) {
            yac yacVar = (yac) arrayList.get(this.a);
            if (fbcVar.getMeasuredWidth() <= 0 || yacVar != null) {
                return;
            }
            arrayList.set(this.a, new yac(fbcVar, this.d, (fbcVar.getMeasuredWidth() - fbcVar.getPaddingLeft()) - fbcVar.getPaddingRight()));
        }
    }
}
