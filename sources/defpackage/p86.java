package defpackage;

import java.util.ArrayList;
public final class p86 {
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
        String a = g54.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = g54.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? hl6Var = new hl6();
        hl6Var.g = str2;
        hl6Var.h = a;
        hl6Var.i = str;
        this.c.add(hl6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
