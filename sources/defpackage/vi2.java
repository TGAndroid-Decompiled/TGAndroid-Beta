package defpackage;
public abstract class vi2 extends h2 {
    public static final li4 e;

    static {
        aa4 aa4Var = new aa4(vi2.class, "ChunkOffsetBox.java");
        e = aa4Var.e(aa4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        a4d b = aa4.b(e, this, this);
        rg9.a().getClass();
        rg9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        i5b i5bVar = (i5b) this;
        pp1.r(aa4.b(i5b.h, i5bVar, i5bVar));
        return jm9.k(sb, i5bVar.f.length, "]");
    }
}
