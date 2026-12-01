package defpackage;
public final class poa extends xkb implements iu4 {
    public boolean a;
    public mo4 b;
    public Throwable c;
    public final uoa d;

    public poa(uoa uoaVar, dy2 dy2Var) {
        super(3, dy2Var);
        this.d = uoaVar;
    }

    @Override
    public final Object a(Object obj, Object obj2, Object obj3) {
        poa poaVar = new poa(this.d, (dy2) obj3);
        poaVar.b = (mo4) obj;
        poaVar.c = (Throwable) obj2;
        return poaVar.invokeSuspend(gec.a);
    }

    @Override
    public final Object invokeSuspend(Object obj) {
        boolean z = this.a;
        if (z) {
            if (z) {
                i3f.b(obj);
            } else {
                nmb.g("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        } else {
            i3f.b(obj);
            mo4 mo4Var = this.b;
            Throwable th = this.c;
            mea a = this.d.b.a(null);
            iea ieaVar = new iea(a, null, null);
            StringBuilder sb = new StringBuilder("Init session datastore failed with exception message: ");
            sb.append(th.getMessage());
            sb.append(". Emit fallback session ");
            et2.w(sb, a.a, "FirebaseSessions");
            this.b = null;
            this.a = true;
            Object c = mo4Var.c(ieaVar, this);
            zy2 zy2Var = zy2.a;
            if (c == zy2Var) {
                return zy2Var;
            }
        }
        return gec.a;
    }
}
