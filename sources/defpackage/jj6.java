package defpackage;

import java.util.ArrayList;
public final class jj6 {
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
        String a = qb4.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = qb4.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? ew6Var = new ew6();
        ew6Var.g = str2;
        ew6Var.h = a;
        ew6Var.i = str;
        this.c.add(ew6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
