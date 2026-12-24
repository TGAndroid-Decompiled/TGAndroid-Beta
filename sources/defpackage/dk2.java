package defpackage;
public abstract class dk2 extends h2 {
    public static final gm3 e;

    static {
        pb4 pb4Var = new pb4(dk2.class, "ChunkOffsetBox.java");
        e = pb4Var.e(pb4Var.d("toString", "com.coremedia.iso.boxes.ChunkOffsetBox", "", "", "java.lang.String"));
    }

    public final String toString() {
        yja b = pb4.b(e, this, this);
        ym9.a().getClass();
        ym9.b(b);
        StringBuilder sb = new StringBuilder(getClass().getSimpleName());
        sb.append("[entryCount=");
        fcb fcbVar = (fcb) this;
        xr1.s(pb4.b(fcb.h, fcbVar, fcbVar));
        return nu9.l(sb, fcbVar.f.length, "]");
    }
}
