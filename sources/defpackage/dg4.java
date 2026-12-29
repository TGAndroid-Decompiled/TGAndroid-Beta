package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class dg4 implements Runnable {
    public final byte a = 0;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public dg4(pg4 pg4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = pg4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        ii4 ii4Var;
        switch (this.a) {
            case 0:
                pg4 pg4Var = (pg4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    ii4Var = (ii4) pg4Var.n.get(str);
                } else {
                    ii4Var = (ii4) pg4Var.h.get(str);
                }
                ii4 ii4Var2 = ii4Var;
                if (ii4Var2 != null) {
                    Utilities.d.b(new p50(ii4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    pg4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                xfb xfbVar = (xfb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                flc flcVar = (flc) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                xfbVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    flcVar = xfbVar.x(j4);
                }
                if (flcVar != null) {
                    if (tLObject instanceof okd) {
                        okd okdVar = (okd) tLObject;
                        for (int i = 0; i < okdVar.stories.size(); i++) {
                            for (int i2 = 0; i2 < flcVar.stories.size(); i2++) {
                                if (flcVar.stories.get(i2).id == okdVar.stories.get(i).id) {
                                    flcVar.stories.set(i2, okdVar.stories.get(i));
                                    xfbVar.Y(j4, okdVar.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            igb igbVar = xfbVar.k;
                            igbVar.b.a.b(new hgb(igbVar, flcVar, (byte) 0));
                        }
                    }
                    ex7.f(xfbVar.a).k(334, new Object[0]);
                    return;
                }
                return;
        }
    }

    public dg4(xfb xfbVar, long j, boolean z, flc flcVar, long j2, TLObject tLObject) {
        this.e = xfbVar;
        this.b = j;
        this.c = z;
        this.f = flcVar;
        this.d = j2;
        this.h = tLObject;
    }
}
