package defpackage;
public abstract class mbe implements Cloneable {
    public final kde a;
    public kde b;

    public mbe(kde kdeVar) {
        this.a = kdeVar;
        if (!kdeVar.m()) {
            this.b = (kde) kdeVar.d(4);
        } else {
            nf6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final kde a() {
        boolean m = this.b.m();
        kde kdeVar = this.b;
        if (m) {
            kdeVar.getClass();
            qle.c.a(kdeVar.getClass()).zzf(kdeVar);
            kdeVar.j();
            kdeVar = this.b;
        }
        kdeVar.getClass();
        if (kde.c(kdeVar, true)) {
            return kdeVar;
        }
        throw new cpe();
    }

    public final void b() {
        if (!this.b.m()) {
            kde kdeVar = (kde) this.a.d(4);
            qle.c.a(kdeVar.getClass()).zzg(kdeVar, this.b);
            this.b = kdeVar;
        }
    }

    public final Object clone() {
        mbe mbeVar = (mbe) this.a.d(5);
        boolean m = this.b.m();
        kde kdeVar = this.b;
        if (m) {
            kdeVar.getClass();
            qle.c.a(kdeVar.getClass()).zzf(kdeVar);
            kdeVar.j();
            kdeVar = this.b;
        }
        mbeVar.b = kdeVar;
        return mbeVar;
    }
}
