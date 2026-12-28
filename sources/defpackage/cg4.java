package defpackage;

import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;
public final class cg4 implements Runnable {
    public final byte a = 1;
    public final long b;
    public final boolean c;
    public final long d;
    public final Object e;
    public final Object f;
    public final Object h;

    public cg4(og4 og4Var, boolean z, String str, long j, long j2, Float f) {
        this.e = og4Var;
        this.c = z;
        this.f = str;
        this.b = j;
        this.d = j2;
        this.h = f;
    }

    @Override
    public final void run() {
        hi4 hi4Var;
        switch (this.a) {
            case 0:
                og4 og4Var = (og4) this.e;
                boolean z = this.c;
                String str = (String) this.f;
                long j = this.b;
                long j2 = this.d;
                Float f = (Float) this.h;
                if (z) {
                    hi4Var = (hi4) og4Var.n.get(str);
                } else {
                    hi4Var = (hi4) og4Var.h.get(str);
                }
                hi4 hi4Var2 = hi4Var;
                if (hi4Var2 != null) {
                    Utilities.d.b(new p50(hi4Var2, f, j2, j, (byte) 3));
                    return;
                } else if (j2 != 0) {
                    og4Var.y.put(str, Long.valueOf(j2));
                    return;
                } else {
                    return;
                }
            default:
                deb debVar = (deb) this.e;
                long j3 = this.b;
                boolean z2 = this.c;
                nic nicVar = (nic) this.f;
                long j4 = this.d;
                TLObject tLObject = (TLObject) this.h;
                debVar.D.remove(Long.valueOf(j3));
                if (!z2) {
                    nicVar = debVar.x(j4);
                }
                if (nicVar != null) {
                    if (tLObject instanceof uhd) {
                        uhd uhdVar = (uhd) tLObject;
                        for (int i = 0; i < uhdVar.stories.size(); i++) {
                            for (int i2 = 0; i2 < nicVar.stories.size(); i2++) {
                                if (nicVar.stories.get(i2).id == uhdVar.stories.get(i).id) {
                                    nicVar.stories.set(i2, uhdVar.stories.get(i));
                                    debVar.Y(j4, uhdVar.stories.get(i));
                                }
                            }
                        }
                        if (!z2) {
                            peb pebVar = debVar.k;
                            pebVar.b.a.b(new neb(pebVar, nicVar, (byte) 0));
                        }
                    }
                    yv7.f(debVar.a).k(334, new Object[0]);
                    return;
                }
                return;
        }
    }

    public cg4(deb debVar, long j, boolean z, nic nicVar, long j2, TLObject tLObject) {
        this.e = debVar;
        this.b = j;
        this.c = z;
        this.f = nicVar;
        this.d = j2;
        this.h = tLObject;
    }
}
