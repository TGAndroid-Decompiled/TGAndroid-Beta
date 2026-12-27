package defpackage;

import org.telegram.tgnet.tl.TL_account;
public final class a4b implements qhe {
    public final c4b a;
    public final qhe b;
    public final long c;
    public final boolean d;

    public a4b(c4b c4bVar, qhe qheVar, long j, boolean z) {
        this.a = c4bVar;
        this.b = qheVar;
        this.c = j;
        this.d = z;
    }

    @Override
    public final void a(Object obj) {
        long j;
        v8c v8cVar;
        c4b c4bVar = this.a;
        qhe qheVar = this.b;
        long j2 = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            c4bVar.l(2, qheVar);
            return;
        }
        TL_account.simBindState simbindstate = c4bVar.c;
        if (!c4bVar.a && !c4bVar.p() && (simbindstate == null || ((v8cVar = simbindstate.prompt) != v8c.simBindPromptBind && v8cVar != v8c.simBindPromptPermission))) {
            c4bVar.l(0, qheVar);
            return;
        }
        if (simbindstate != null && simbindstate.last_seq >= j2) {
            i = 1;
        } else if (!z) {
            StringBuilder o = g19.o(j2, "verify: report ", " not taken, last_seq ");
            if (simbindstate != null) {
                j = simbindstate.last_seq;
            } else {
                j = 0;
            }
            o.append(j);
            c4bVar.v(o.toString());
            long d = c4bVar.d("recovery", true);
            if (d == 0) {
                c4bVar.l(2, qheVar);
                return;
            }
            c4bVar.K = d;
            c4bVar.L = new a4b(c4bVar, qheVar, d, true);
            return;
        }
        c4bVar.l(i, qheVar);
    }
}
