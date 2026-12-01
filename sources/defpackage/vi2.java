package defpackage;
public abstract class vi2 extends h2 {
    public static final li4 e;

    static {
        aa4 aa4Var = new aa4(vi2.class, "ChunkOffsetBox.java");
        e = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        e4d b = aa4.b(e, this, this);
        ug9.a().getClass();
        ug9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        m5b m5bVar = (m5b) this;
        pp1.r(aa4.b(m5b.h, m5bVar, m5bVar));
        return nm9.k(sb, m5bVar.f.length, "]");
    }
}
