package defpackage;

import java.util.HashMap;
public final class gs6 {
    public byte a;
    public String b;
    public mqb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, r15 r15Var, int i) {
        gqb d;
        mqb mqbVar = (mqb) this.g.get(str);
        if (mqbVar != null) {
            Object c = mqbVar.c(r15Var);
            if (c instanceof gqb) {
                return ((gqb) c).a;
            }
            if ((c instanceof String) && (d = mqb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, r15 r15Var, float f) {
        mqb mqbVar = (mqb) this.g.get(str);
        if (mqbVar == null) {
            return f;
        }
        return mqb.f(mqbVar.c(r15Var), f);
    }

    public final String c(String str, r15 r15Var, String str2) {
        String g;
        mqb mqbVar = (mqb) this.g.get(str);
        if (mqbVar != null) {
            Object c = mqbVar.c(r15Var);
            if (c == null) {
                g = null;
            } else {
                g = mqb.g(c);
            }
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
