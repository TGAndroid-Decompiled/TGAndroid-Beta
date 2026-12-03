package defpackage;
public abstract class ij2 extends h2 {
    public static final fj4 e;

    static {
        ua4 ua4Var = new ua4(ij2.class, "ChunkOffsetBox.java");
        e = ua4Var.e(ua4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        c5d b = ua4.b(e, this, this);
        jh9.a().getClass();
        jh9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        e6b e6bVar = (e6b) this;
        cq1.r(ua4.b(e6b.h, e6bVar, e6bVar));
        return cn9.l(sb, e6bVar.f.length, "]");
    }
}
