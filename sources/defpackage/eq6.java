package defpackage;

import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
public abstract class eq6 {
    public dq6 A;
    public CharSequence a;
    public boolean b;
    public String c;
    public long d;
    public TLRPC.Photo e;
    public s67 f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public long m;
    public ArrayList n;
    public nq6 o;
    public ArrayList p;
    public ArrayList q;
    public ArrayList r;
    public qhc s;
    public long t;
    public boolean u;
    public boolean v;
    public boolean w;
    public int x;
    public long y;
    public Boolean z;

    public abstract String a();

    public final boolean b() {
        ArrayList arrayList;
        if (!this.b) {
            return false;
        }
        qhc qhcVar = this.s;
        if (qhcVar != null && (qhcVar.t || qhcVar.a > 0 || qhcVar.b > 0)) {
            return true;
        }
        dq6 dq6Var = this.A;
        if ((dq6Var == null || dq6Var.b()) && this.o == null && this.j == null && (((arrayList = this.p) == null || arrayList.isEmpty()) && this.g == null)) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        Boolean bool = this.z;
        if (bool == null) {
            return rha.d1;
        }
        return bool.booleanValue();
    }

    public boolean d() {
        if ((this instanceof lq6) && ((lq6) this).d()) {
            return true;
        }
        return false;
    }

    public void e() {
        this.a = null;
        this.g = null;
        this.e = null;
        this.f = null;
        this.c = null;
        this.i = null;
        this.h = null;
        this.j = null;
        this.l = null;
        this.k = null;
        this.u = false;
        this.v = false;
        this.w = false;
        this.x = 0;
        this.p = null;
        this.s = null;
        this.n = null;
        this.o = null;
        this.r = null;
        this.A = null;
        this.z = null;
    }
}
