package defpackage;
public abstract class oae implements Cloneable {
    public final mce a;
    public mce b;

    public oae(mce mceVar) {
        this.a = mceVar;
        if (!mceVar.m()) {
            this.b = (mce) mceVar.d(4);
        } else {
            te6.i("Default instance must be immutable.");
            throw null;
        }
    }

    public final mce a() {
        boolean m = this.b.m();
        mce mceVar = this.b;
        if (m) {
            mceVar.getClass();
            ske.c.a(mceVar.getClass()).zzf(mceVar);
            mceVar.j();
            mceVar = this.b;
        }
        mceVar.getClass();
        if (mce.c(mceVar, true)) {
            return mceVar;
        }
        throw new eoe();
    }

    public final void b() {
        if (!this.b.m()) {
            mce mceVar = (mce) this.a.d(4);
            ske.c.a(mceVar.getClass()).zzg(mceVar, this.b);
            this.b = mceVar;
        }
    }

    public final Object clone() {
        oae oaeVar = (oae) this.a.d(5);
        boolean m = this.b.m();
        mce mceVar = this.b;
        if (m) {
            mceVar.getClass();
            ske.c.a(mceVar.getClass()).zzf(mceVar);
            mceVar.j();
            mceVar = this.b;
        }
        oaeVar.b = mceVar;
        return oaeVar;
    }
}
