package defpackage;

import java.util.ArrayList;
public final class cd6 {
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
        String a = u74.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = u74.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? up6Var = new up6();
        up6Var.g = str2;
        up6Var.h = a;
        up6Var.i = str;
        this.c.add(up6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
