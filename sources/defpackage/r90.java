package defpackage;

import java.util.List;
public final class r90 {
    public t90 a;
    public List b;
    public List c;
    public Boolean d;
    public n13 e;
    public List f;
    public int g;
    public byte h;

    public final s90 a() {
        t90 t90Var;
        if (this.h == 1 && (t90Var = this.a) != null) {
            return new s90(t90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        knb.g(wt2.o("Missing required properties:", sb));
        return null;
    }
}
