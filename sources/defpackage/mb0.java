package defpackage;

import java.util.List;
public final class mb0 {
    public ob0 a;
    public List b;
    public List c;
    public Boolean d;
    public h43 e;
    public List f;
    public int g;
    public byte h;

    public final nb0 a() {
        ob0 ob0Var;
        if (this.h == 1 && (ob0Var = this.a) != null) {
            return new nb0(ob0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        dld.b(sw2.o("Missing required properties:", sb));
        return null;
    }
}
