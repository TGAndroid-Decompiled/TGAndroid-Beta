package defpackage;
public abstract class vi2 extends h2 {
    public static final mi4 e;

    static {
        ba4 ba4Var = new ba4(vi2.class, "ChunkOffsetBox.java");
        e = ba4Var.e(ba4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        d4d b = ba4.b(e, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        l5b l5bVar = (l5b) this;
        pp1.r(ba4.b(l5b.h, l5bVar, l5bVar));
        return mm9.k(sb, l5bVar.f.length, "]");
    }
}
