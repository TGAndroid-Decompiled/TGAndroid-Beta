package defpackage;
public abstract class dk2 extends h2 {
    public static final vl4 e;

    static {
        pb4 pb4Var = new pb4(dk2.class, "ChunkOffsetBox.java");
        e = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        wha b = pb4.b(e, this, this);
        yk9.a().getClass();
        yk9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        gab gabVar = (gab) this;
        ds1.s(pb4.b(gab.h, gabVar, gabVar));
        return ms9.k(sb, gabVar.f.length, "]");
    }
}
