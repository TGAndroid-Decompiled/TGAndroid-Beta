package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
public final class v20 {
    public final c50 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final rf3 b = new rf3();
    public d50 d = d50.e;
    public ByteBuffer g = h50.a;

    public v20(cyf cyfVar, zq9 zq9Var) {
        this.c = new c50(zq9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        rf3 rf3Var = this.b;
        boolean z5 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    rf3Var.d(this.d);
                    this.e = true;
                } catch (g50 e) {
                    throw xe4.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                u20 u20Var = (u20) listIterator.next();
                if (u20Var.b == -1) {
                    x20 x20Var = u20Var.a;
                    if (x20Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            x20Var.j();
                            long j = x20Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                u20Var.b = Integer.MIN_VALUE;
                                this.i--;
                            } else {
                                u20Var.b = rf3Var.a(x20Var.a, j);
                            }
                        } catch (g50 e2) {
                            throw xe4.b(e2, "Unhandled format while adding source " + u20Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return h50.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                u20 u20Var2 = (u20) listIterator2.next();
                int i = u20Var2.b;
                rf3 rf3Var2 = this.b;
                rf3Var2.c();
                if (rf3Var2.a.indexOfKey(i) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x20 x20Var2 = u20Var2.a;
                if (!z2) {
                    z3 = x20Var2.m;
                } else if (x20Var2.o()) {
                    rf3 rf3Var3 = this.b;
                    rf3Var3.c();
                    long j2 = rf3Var3.j;
                    SparseArray sparseArray = rf3Var3.a;
                    String str = ayc.a;
                    if (sparseArray.indexOfKey(i) >= 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    alf.p("Source not found.", z4);
                    rf3Var3.j = Math.max(j2, ((qf3) sparseArray.get(i)).a);
                    rf3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = re3.a;
                    synchronized (re3.class) {
                    }
                    if (!rf3Var3.k && rf3Var3.f()) {
                        re3.c();
                        rf3Var3.k = true;
                    }
                    u20Var2.b = Integer.MIN_VALUE;
                    this.i--;
                    z3 = x20Var2.m;
                } else {
                    z3 = false;
                }
                if (z3) {
                    listIterator2.remove();
                }
            }
            ArrayList arrayList = this.a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                u20 u20Var3 = (u20) obj;
                int i3 = u20Var3.b;
                try {
                    this.b.g(i3, u20Var3.a.j());
                } catch (g50 e3) {
                    throw xe4.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
                }
            }
        }
        if (!this.g.hasRemaining()) {
            this.g = this.b.e();
        }
        ByteBuffer byteBuffer = this.g;
        if (this.c.f()) {
            if (!this.g.hasRemaining() && this.i == 0 && this.b.f()) {
                z5 = true;
            }
            c50 c50Var = this.c;
            if (z5) {
                c50Var.h();
            } else {
                c50Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        re3.b();
        if (b() && !this.h) {
            re3.c();
            this.h = true;
        }
        return byteBuffer;
    }

    public final boolean b() {
        boolean z;
        if (!this.g.hasRemaining() && this.i == 0 && this.b.f()) {
            z = true;
        } else {
            z = false;
        }
        c50 c50Var = this.c;
        if (c50Var.f()) {
            z = c50Var.e();
        }
        if (z && !this.h) {
            re3.c();
            this.h = true;
        }
        return z;
    }

    public final x20 c(q14 q14Var, ix4 ix4Var) {
        boolean z;
        if (ix4Var.Q != -1) {
            z = true;
        } else {
            z = false;
        }
        alf.f(z);
        try {
            x20 x20Var = new x20(this.d, q14Var, ix4Var);
            if (Objects.equals(this.d, d50.e)) {
                d50 d50Var = x20Var.a;
                this.d = d50Var;
                this.c.a(d50Var);
                c50 c50Var = this.c;
                e50 e50Var = new e50();
                e50Var.a = 0L;
                c50Var.b(e50Var.a());
                LinkedHashMap linkedHashMap = re3.a;
                synchronized (re3.class) {
                }
            }
            this.a.add(new u20(x20Var));
            this.i++;
            re3.b();
            return x20Var;
        } catch (g50 e) {
            throw xe4.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        t20 t20Var = new t20((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        o76 o76Var = new o76(it, t20Var);
        while (o76Var.hasNext()) {
            x20 x20Var = ((u20) o76Var.next()).a;
            alf.q(!x20Var.m);
            x20Var.g.j();
            x20Var.h.j();
            x20Var.d.clear();
            x20Var.b.clear();
            x20Var.c.clear();
            x20Var.m = true;
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
        }
        this.a.clear();
        rf3 rf3Var = this.b;
        rf3Var.a.clear();
        rf3Var.b = 0;
        d50 d50Var = d50.e;
        rf3Var.c = d50Var;
        rf3Var.d = -1;
        rf3Var.e = new pf3[0];
        rf3Var.f = -9223372036854775807L;
        rf3Var.g = -1L;
        rf3Var.h = 0L;
        rf3Var.i = Long.MAX_VALUE;
        rf3Var.j = 0L;
        rf3Var.k = false;
        re3.c();
        this.c.j();
        this.i = 0;
        this.g = h50.a;
        this.d = d50Var;
        this.h = false;
        re3.c();
    }
}
