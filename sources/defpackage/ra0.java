package defpackage;

import java.util.List;
public final class ra0 {
    public ta0 a;
    public List b;
    public List c;
    public Boolean d;
    public yz2 e;
    public List f;
    public int g;
    public byte h;

    public final sa0 a() {
        ta0 ta0Var;
        if (this.h == 1 && (ta0Var = this.a) != null) {
            return new sa0(ta0Var, this.b, this.c, this.d, this.e, this.f, this.g);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" execution");
        }
        if ((this.h & 1) == 0) {
            sb.append(" uiOrientation");
        }
        une.b(os2.o("Missing required properties:", sb));
        return null;
    }
}
