package defpackage;

import java.util.ArrayList;
public final class h86 {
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
        String a = z54.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = z54.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? yk6Var = new yk6();
        yk6Var.g = str2;
        yk6Var.h = a;
        yk6Var.i = str;
        this.c.add(yk6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
