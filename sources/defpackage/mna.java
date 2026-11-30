package defpackage;
public final class mna extends vjb implements mt4 {
    public boolean a;
    public pn4 b;
    public Throwable c;
    public final rna d;

    public mna(rna rnaVar, kx2 kx2Var) {
        super(3, kx2Var);
        this.d = rnaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        mna mnaVar = new mna(this.d, (kx2) obj3);
        mnaVar.b = (pn4) obj;
        mnaVar.c = (Throwable) obj2;
        return mnaVar.invokeSuspend(edc.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                e2f.b(obj);
            } else {
                llb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            e2f.b(obj);
            pn4 pn4Var = this.b;
            Throwable th = this.c;
            lda a = this.d.b.a(null);
            hda hdaVar = new hda(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            ls2.w(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = pn4Var.c(hdaVar, this);
            gy2 gy2Var = gy2.a;
            if (c == gy2Var) {
                return gy2Var;
            }
        }
        return edc.a;
    }
}
