package defpackage;
public abstract class rbf {
    public void a(gaf gafVar, gaf gafVar2) {
        gafVar.b = gafVar2;
    }

    public void b(gaf gafVar, Thread thread) {
        gafVar.a = thread;
    }

    public boolean c(gff gffVar, ome omeVar, ome omeVar2) {
        synchronized (gffVar) {
            if (gffVar.b == omeVar) {
                gffVar.b = omeVar2;
                return true;
            }
            return false;
        }
    }

    public boolean d(gff gffVar, Object obj, Object obj2) {
        synchronized (gffVar) {
            if (gffVar.a == obj) {
                gffVar.a = obj2;
                return true;
            }
            return false;
        }
    }

    public boolean e(gff gffVar, gaf gafVar, gaf gafVar2) {
        synchronized (gffVar) {
            if (gffVar.c == gafVar) {
                gffVar.c = gafVar2;
                return true;
            }
            return false;
        }
    }
}
