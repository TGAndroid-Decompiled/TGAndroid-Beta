package defpackage;
public abstract class nj2 extends g2 {
    public static final ae3 e;

    static {
        mc4 mc4Var = new mc4(nj2.class, "ChunkOffsetBox.java");
        e = mc4Var.e(mc4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        fha b = mc4.b(e, this, this);
        hk9.a().getClass();
        hk9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        s8b s8bVar = (s8b) this;
        mq1.q(mc4.b(s8b.h, s8bVar, s8bVar));
        return emb.k(sb, s8bVar.f.length, "]");
    }
}
