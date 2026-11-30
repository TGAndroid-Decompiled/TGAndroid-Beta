package defpackage;

import java.util.ArrayList;
public final class m76 {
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
        String a = d54.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = d54.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? dk6Var = new dk6();
        dk6Var.g = str2;
        dk6Var.h = a;
        dk6Var.i = str;
        this.c.add(dk6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
