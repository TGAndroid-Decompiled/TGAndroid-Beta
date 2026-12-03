package defpackage;

import java.util.ArrayList;
public final class ia6 {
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
        String a = x64.a(this.f);
        StringBuilder sb = this.h;
        if (sb != null) {
            str = x64.a(sb.toString());
        } else {
            str = null;
        }
        String str2 = this.e;
        ?? zm6Var = new zm6();
        zm6Var.g = str2;
        zm6Var.h = a;
        zm6Var.i = str;
        this.c.add(zm6Var);
        this.d = null;
        this.i = false;
        this.e = null;
        this.f = null;
        this.h = null;
    }
}
