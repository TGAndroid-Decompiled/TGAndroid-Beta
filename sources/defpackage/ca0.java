package defpackage;

import java.util.List;
public final class ca0 {
    public ea0 a;
    public List b;
    public List c;
    public Boolean d;
    public x13 e;
    public List f;
    public int g;
    public byte h;

    public final da0 a() {
        ea0 ea0Var;
        if (this.h == 1 && (ea0Var = this.a) != null) {
            return new da0(ea0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        bqb.d(lu2.n("Missing required properties:", sb));
        return null;
    }
}
