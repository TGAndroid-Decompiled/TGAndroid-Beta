package defpackage;
public abstract class jm2 extends g2 {
    public static final up4 e;

    static {
        jg4 jg4Var = new jg4(jm2.class, "ChunkOffsetBox.java");
        e = jg4Var.e(jg4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        qra b = jg4.b(e, this, this);
        st9.a().getClass();
        st9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        dkb dkbVar = (dkb) this;
        ds1.q(jg4.b(dkb.h, dkbVar, dkbVar));
        return xyb.i(sb, dkbVar.f.length, "]");
    }
}
