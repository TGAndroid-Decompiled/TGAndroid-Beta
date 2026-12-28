package defpackage;

import java.util.ArrayList;
public final class ed6 {
    public StringBuilder d;
    public String e;
    public String f;
    public char g;
    public StringBuilder h;
    public int a = 1;
    public final StringBuilder b = new StringBuilder();
    public final ArrayList c = new ArrayList();
    public boolean i = false;

    public final void a() {
        String str;
        if (!this.i) {
            return;
        }
        String a = a84.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = a84.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? wp6Var = new wp6();
        wp6Var.g = str2;
        wp6Var.h = a;
        wp6Var.i = str;
        this.c.add(wp6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
