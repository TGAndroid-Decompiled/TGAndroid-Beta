package defpackage;
public final class cta implements d8f {
    public final eta a;
    public final d8f b;
    public final long c;
    public final boolean d;

    public cta(eta etaVar, d8f d8fVar, long j, boolean z) {
        this.a = etaVar;
        this.b = d8fVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void a(Object obj) {
        long j;
        zoc zocVar;
        eta etaVar = this.a;
        d8f d8fVar = this.b;
        long j2 = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            etaVar.l(2, d8fVar);
            return;
        }
        l4d l4dVar = etaVar.c;
        if (!etaVar.a && !etaVar.p() && (l4dVar == null || ((zocVar = l4dVar.prompt) != zoc.simBindPromptBind && zocVar != zoc.simBindPromptPermission))) {
            etaVar.l(0, d8fVar);
            return;
        }
        if (l4dVar != null && l4dVar.last_seq >= j2) {
            i = 1;
        } else if (!z) {
            StringBuilder o = vs8.o(j2, "verify: report ", " not taken, last_seq ");
            if (l4dVar != null) {
                j = l4dVar.last_seq;
            } else {
                j = 0;
            }
            o.append(j);
            etaVar.v(o.toString());
            long d = etaVar.d("recovery", true);
            if (d == 0) {
                etaVar.l(2, d8fVar);
                return;
            }
            etaVar.K = d;
            etaVar.L = new cta(etaVar, d8fVar, d, true);
            return;
        }
        etaVar.l(i, d8fVar);
    }
}
