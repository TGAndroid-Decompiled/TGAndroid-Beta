package defpackage;
public abstract class e3f {
    public static final Object a(long j, ft4 ft4Var, ix2 ix2Var) {
        Object hq2Var;
        Object C;
        if (j > 0) {
            dvb dvbVar = new dvb(j, ix2Var);
            dte.c(dvbVar, true, new pp3(xke.b(dvbVar.e.getContext()).a(dvbVar.f, dvbVar, dvbVar.d)));
            try {
                iac.a(2, ft4Var);
                hq2Var = ft4Var.invoke(dvbVar, dvbVar);
            } catch (Throwable th) {
                hq2Var = new hq2(th, false);
            }
            Object obj = ey2.a;
            if (hq2Var != obj && (C = dvbVar.C(hq2Var)) != vhd.b) {
                if (C instanceof hq2) {
                    Throwable th2 = ((hq2) C).a;
                    if ((th2 instanceof cvb) && ((cvb) th2).a == dvbVar) {
                        if (hq2Var instanceof hq2) {
                            throw ((hq2) hq2Var).a;
                        }
                    } else {
                        throw th2;
                    }
                } else {
                    hq2Var = vhd.a(C);
                }
                return hq2Var;
            }
            return obj;
        }
        throw new cvb("Timed out immediately", null);
    }
}
