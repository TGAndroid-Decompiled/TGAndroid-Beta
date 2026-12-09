package defpackage;
public abstract class rj2 extends h2 {
    public static final so4 e;

    static {
        cb4 cb4Var = new cb4(rj2.class, "ChunkOffsetBox.java");
        e = cb4Var.e(cb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        uga b = cb4.b(e, this, this);
        gk9.a().getClass();
        gk9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        y8b y8bVar = (y8b) this;
        nq1.s(cb4.b(y8b.h, y8bVar, y8bVar));
        return op9.l(sb, y8bVar.f.length, "]");
    }
}
