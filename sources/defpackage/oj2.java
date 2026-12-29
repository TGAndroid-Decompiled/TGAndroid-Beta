package defpackage;
public abstract class oj2 extends g2 {
    public static final be3 e;

    static {
        nc4 nc4Var = new nc4(oj2.class, "ChunkOffsetBox.java");
        e = nc4Var.e(nc4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        zia b = nc4.b(e, this, this);
        zl9.a().getClass();
        zl9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        lab labVar = (lab) this;
        oq1.q(nc4.b(lab.h, labVar, labVar));
        return mob.k(sb, labVar.f.length, "]");
    }
}
