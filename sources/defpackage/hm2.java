package defpackage;
public abstract class hm2 extends g2 {
    public static final sp4 e;

    static {
        hg4 hg4Var = new hg4(hm2.class, "ChunkOffsetBox.java");
        e = hg4Var.e(hg4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        qqa b = hg4.b(e, this, this);
        ss9.a().getClass();
        ss9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        ejb ejbVar = (ejb) this;
        bs1.q(hg4.b(ejb.h, ejbVar, ejbVar));
        return bxb.j(sb, ejbVar.f.length, "]");
    }
}
