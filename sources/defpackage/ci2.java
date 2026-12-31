package defpackage;
public abstract class ci2 extends g2 {
    public static final lh3 e;

    static {
        ma4 ma4Var = new ma4(ci2.class, "ChunkOffsetBox.java");
        e = ma4Var.e(ma4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        sca b = ma4.b(e, this, this);
        ng9.a().getClass();
        ng9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        n3b n3bVar = (n3b) this;
        vp1.q(ma4.b(n3b.h, n3bVar, n3bVar));
        return loa.l(sb, n3bVar.f.length, "]");
    }
}
