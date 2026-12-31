package defpackage;
public final class foa implements yjf {
    public final hoa a;
    public final yjf b;
    public final long c;
    public final boolean d;

    public foa(hoa hoaVar, yjf yjfVar, long j, boolean z) {
        this.a = hoaVar;
        this.b = yjfVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void a(Object obj) {
        long j;
        awc awcVar;
        hoa hoaVar = this.a;
        yjf yjfVar = this.b;
        long j2 = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            hoaVar.l(2, yjfVar);
            return;
        }
        hfd hfdVar = hoaVar.c;
        if (!hoaVar.a && !hoaVar.p() && (hfdVar == null || ((awcVar = hfdVar.prompt) != awc.simBindPromptBind && awcVar != awc.simBindPromptPermission))) {
            hoaVar.l(0, yjfVar);
            return;
        }
        if (hfdVar != null && hfdVar.last_seq >= j2) {
            i = 1;
        } else if (!z) {
            StringBuilder o = qp8.o(j2, "verify: report ", " not taken, last_seq ");
            if (hfdVar != null) {
                j = hfdVar.last_seq;
            } else {
                j = 0;
            }
            o.append(j);
            hoaVar.v(o.toString());
            long d = hoaVar.d("recovery", true);
            if (d == 0) {
                hoaVar.l(2, yjfVar);
                return;
            }
            hoaVar.K = d;
            hoaVar.L = new foa(hoaVar, yjfVar, d, true);
            return;
        }
        hoaVar.l(i, yjfVar);
    }
}
