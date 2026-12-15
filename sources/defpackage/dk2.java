package defpackage;
public abstract class dk2 extends h2 {
    public static final yl4 e;

    static {
        sb4 sb4Var = new sb4(dk2.class, "ChunkOffsetBox.java");
        e = sb4Var.e(sb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        aia b = sb4.b(e, this, this);
        cl9.a().getClass();
        cl9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        kab kabVar = (kab) this;
        ds1.s(sb4.b(kab.h, kabVar, kabVar));
        return qs9.k(sb, kabVar.f.length, "]");
    }
}
