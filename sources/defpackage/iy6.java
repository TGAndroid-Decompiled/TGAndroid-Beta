package defpackage;

import java.util.HashMap;
public final class iy6 {
    public byte a;
    public String b;
    public gyb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, s65 s65Var, int i) {
        ayb d;
        gyb gybVar = (gyb) this.g.get(str);
        if (gybVar != null) {
            Object c = gybVar.c(s65Var);
            if (c instanceof ayb) {
                return ((ayb) c).a;
            }
            if ((c instanceof String) && (d = gyb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, s65 s65Var, float f) {
        gyb gybVar = (gyb) this.g.get(str);
        if (gybVar == null) {
            return f;
        }
        return gyb.f(gybVar.c(s65Var), f);
    }

    public final String c(String str, s65 s65Var, String str2) {
        String g;
        gyb gybVar = (gyb) this.g.get(str);
        if (gybVar != null) {
            Object c = gybVar.c(s65Var);
            if (c == null) {
                g = null;
            } else {
                g = gyb.g(c);
            }
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
