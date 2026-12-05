package defpackage;
public abstract class ij2 extends h2 {
    public static final qj4 e;

    static {
        ua4 ua4Var = new ua4(ij2.class, "ChunkOffsetBox.java");
        e = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        s6d b = ua4.b(e, this, this);
        qi9.a().getClass();
        qi9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        t7b t7bVar = (t7b) this;
        cq1.s(ua4.b(t7b.h, t7bVar, t7bVar));
        return io9.k(sb, t7bVar.f.length, "]");
    }
}
