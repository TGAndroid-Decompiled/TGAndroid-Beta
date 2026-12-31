package defpackage;
public final class qpg implements nh1 {
    public final shf a;

    public qpg(shf shfVar) {
        this.a = shfVar;
    }

    @Override
    public final void a(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    @Override
    public final void b(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    @Override
    public final void c(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    @Override
    public final void d(dsg dsgVar) {
        z6i.i(dsgVar, "channel must not be null");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && qpg.class == obj.getClass() && this.a == ((qpg) obj).a) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
