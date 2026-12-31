package defpackage;
public abstract class qdh implements Cloneable {
    public final ofh a;
    public ofh b;

    public qdh(ofh ofhVar) {
        this.a = ofhVar;
        if (!ofhVar.m()) {
            this.b = (ofh) ofhVar.d(4);
        } else {
            qf6.j("Default instance must be immutable.");
            throw null;
        }
    }

    public final ofh a() {
        boolean m = this.b.m();
        ofh ofhVar = this.b;
        if (m) {
            ofhVar.getClass();
            tnh.c.a(ofhVar.getClass()).zzf(ofhVar);
            ofhVar.j();
            ofhVar = this.b;
        }
        ofhVar.getClass();
        if (ofh.c(ofhVar, true)) {
            return ofhVar;
        }
        throw new erh();
    }

    public final void b() {
        if (!this.b.m()) {
            ofh ofhVar = (ofh) this.a.d(4);
            tnh.c.a(ofhVar.getClass()).zzg(ofhVar, this.b);
            this.b = ofhVar;
        }
    }

    public final Object clone() {
        qdh qdhVar = (qdh) this.a.d(5);
        boolean m = this.b.m();
        ofh ofhVar = this.b;
        if (m) {
            ofhVar.getClass();
            tnh.c.a(ofhVar.getClass()).zzf(ofhVar);
            ofhVar.j();
            ofhVar = this.b;
        }
        qdhVar.b = ofhVar;
        return qdhVar;
    }
}
