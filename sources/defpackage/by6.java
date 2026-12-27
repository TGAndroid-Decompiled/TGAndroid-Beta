package defpackage;

import java.util.HashMap;
public final class by6 {
    public byte a;
    public String b;
    public zxb e;
    public float c = 0.0f;
    public float d = 24.0f;
    public boolean f = true;
    public final HashMap g = new HashMap();

    public final int a(String str, m65 m65Var, int i) {
        txb d;
        zxb zxbVar = (zxb) this.g.get(str);
        if (zxbVar != null) {
            Object c = zxbVar.c(m65Var);
            if (c instanceof txb) {
                return ((txb) c).a;
            }
            if ((c instanceof String) && (d = zxb.d((String) c)) != null) {
                return d.a;
            }
        }
        return i;
    }

    public final float b(String str, m65 m65Var, float f) {
        zxb zxbVar = (zxb) this.g.get(str);
        if (zxbVar == null) {
            return f;
        }
        return zxb.f(zxbVar.c(m65Var), f);
    }

    public final String c(String str, m65 m65Var, String str2) {
        String g;
        zxb zxbVar = (zxb) this.g.get(str);
        if (zxbVar != null) {
            Object c = zxbVar.c(m65Var);
            if (c == null) {
                g = null;
            } else {
                g = zxb.g(c);
            }
            if (g != null) {
                return g;
            }
        }
        return str2;
    }
}
