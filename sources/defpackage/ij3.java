package defpackage;

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
public final class ij3 implements RequestDelegate {
    public final byte a = 1;
    public final long b;
    public final ss7 c;
    public final Object d;
    public final Object e;
    public final TLObject f;
    public final Object g;

    public ij3(jl3 jl3Var, bf bfVar, s8d s8dVar, iqb iqbVar, long j, o7e o7eVar) {
        this.c = jl3Var;
        this.d = bfVar;
        this.e = s8dVar;
        this.f = iqbVar;
        this.b = j;
        this.g = o7eVar;
    }

    @Override
    public final void run(TLObject tLObject, jxb jxbVar) {
        byte b = this.a;
        Object obj = this.g;
        TLObject tLObject2 = this.f;
        Object obj2 = this.d;
        Object obj3 = this.e;
        ss7 ss7Var = this.c;
        switch (b) {
            case 0:
                pm.h3(new vi3((jl3) ss7Var, (bf) obj2, tLObject, (s8d) obj3, (iqb) tLObject2, this.b, jxbVar, (o7e) obj));
                return;
            case 1:
                gg7 gg7Var = (gg7) ss7Var;
                Runnable runnable = (Runnable) obj2;
                e eVar = (e) obj3;
                q8e q8eVar = (q8e) tLObject2;
                sf7 sf7Var = (sf7) obj;
                if (jxbVar == null) {
                    pm.i3(new fe7(gg7Var, this.b, runnable, (byte) 1), 1000L);
                    return;
                }
                pm.h3(new ic7(gg7Var, jxbVar, eVar, q8eVar, (byte) 3));
                if (sf7Var != null) {
                    pm.h3(new he7(sf7Var, jxbVar, (byte) 1));
                    return;
                }
                return;
            default:
                zxa zxaVar = (zxa) ss7Var;
                zxaVar.getClass();
                pm.h3(new vi3(zxaVar, (t11) obj3, (bf) obj2, tLObject, (nxc) tLObject2, jxbVar, this.b, (CharSequence) obj));
                return;
        }
    }

    public ij3(gg7 gg7Var, long j, Runnable runnable, e eVar, q8e q8eVar, sf7 sf7Var) {
        this.c = gg7Var;
        this.b = j;
        this.d = runnable;
        this.e = eVar;
        this.f = q8eVar;
        this.g = sf7Var;
    }

    public ij3(zxa zxaVar, t11 t11Var, bf bfVar, nxc nxcVar, long j, CharSequence charSequence) {
        this.c = zxaVar;
        this.e = t11Var;
        this.d = bfVar;
        this.f = nxcVar;
        this.b = j;
        this.g = charSequence;
    }
}
