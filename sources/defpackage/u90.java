package defpackage;

import java.util.List;
public final class u90 {
    public w90 a;
    public List b;
    public List c;
    public Boolean d;
    public w03 e;
    public List f;
    public int g;
    public byte h;

    public final v90 a() {
        w90 w90Var;
        if (this.h == 1 && (w90Var = this.a) != null) {
            return new v90(w90Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        okb.g(ht2.o("Missing required properties:", sb));
        return null;
    }
}
