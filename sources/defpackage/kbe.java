package defpackage;
public abstract class kbe implements Cloneable {
    public final mbe a;
    public mbe b;
    public boolean c = false;

    public kbe(mbe mbeVar) {
        this.a = mbeVar;
        this.b = (mbe) mbeVar.a(4);
    }

    public final void a(mbe mbeVar) {
        b();
        mbe mbeVar2 = this.b;
        kme kmeVar = kme.c;
        kmeVar.getClass();
        kmeVar.a(mbeVar2.getClass()).d(mbeVar2, mbeVar);
    }

    public final void b() {
        if (this.c) {
            mbe mbeVar = (mbe) this.b.a(4);
            mbe mbeVar2 = this.b;
            kme kmeVar = kme.c;
            kmeVar.getClass();
            kmeVar.a(mbeVar.getClass()).d(mbeVar, mbeVar2);
            this.b = mbeVar;
            this.c = false;
        }
    }

    public final mbe c() {
        boolean z = this.c;
        mbe mbeVar = this.b;
        if (z) {
            return mbeVar;
        }
        kme kmeVar = kme.c;
        kmeVar.getClass();
        kmeVar.a(mbeVar.getClass()).b(mbeVar);
        this.c = true;
        return this.b;
    }

    public final Object clone() {
        kbe kbeVar = (kbe) this.a.a(5);
        kbeVar.a(c());
        return kbeVar;
    }
}
