package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
public final class v10 {
    public final b40 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final ne3 b = new ne3();
    public c40 d = c40.e;
    public ByteBuffer g = g40.a;

    public v10(pvf pvfVar, hp9 hp9Var) {
        this.c = new b40(hp9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        ne3 ne3Var = this.b;
        boolean z5 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    ne3Var.d(this.d);
                    this.e = true;
                } catch (f40 e) {
                    throw td4.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                u10 u10Var = (u10) listIterator.next();
                if (u10Var.b == -1) {
                    x10 x10Var = u10Var.a;
                    if (x10Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            x10Var.j();
                            long j = x10Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                u10Var.b = Integer.MIN_VALUE;
                                this.i--;
                            } else {
                                u10Var.b = ne3Var.a(x10Var.a, j);
                            }
                        } catch (f40 e2) {
                            throw td4.b(e2, "Unhandled format while adding source " + u10Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return g40.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                u10 u10Var2 = (u10) listIterator2.next();
                int i = u10Var2.b;
                ne3 ne3Var2 = this.b;
                ne3Var2.c();
                if (ne3Var2.a.indexOfKey(i) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x10 x10Var2 = u10Var2.a;
                if (!z2) {
                    z3 = x10Var2.m;
                } else if (x10Var2.o()) {
                    ne3 ne3Var3 = this.b;
                    ne3Var3.c();
                    long j2 = ne3Var3.j;
                    SparseArray sparseArray = ne3Var3.a;
                    String str = ovc.a;
                    if (sparseArray.indexOfKey(i) >= 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    nif.p("Source not found.", z4);
                    ne3Var3.j = Math.max(j2, ((me3) sparseArray.get(i)).a);
                    ne3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = nd3.a;
                    synchronized (nd3.class) {
                    }
                    if (!ne3Var3.k && ne3Var3.f()) {
                        nd3.c();
                        ne3Var3.k = true;
                    }
                    u10Var2.b = Integer.MIN_VALUE;
                    this.i--;
                    z3 = x10Var2.m;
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
                u10 u10Var3 = (u10) obj;
                int i3 = u10Var3.b;
                try {
                    this.b.g(i3, u10Var3.a.j());
                } catch (f40 e3) {
                    throw td4.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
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
            b40 b40Var = this.c;
            if (z5) {
                b40Var.h();
            } else {
                b40Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        nd3.b();
        if (b() && !this.h) {
            nd3.c();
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
        b40 b40Var = this.c;
        if (b40Var.f()) {
            z = b40Var.e();
        }
        if (z && !this.h) {
            nd3.c();
            this.h = true;
        }
        return z;
    }

    public final x10 c(j04 j04Var, ew4 ew4Var) {
        boolean z;
        if (ew4Var.Q != -1) {
            z = true;
        } else {
            z = false;
        }
        nif.f(z);
        try {
            x10 x10Var = new x10(this.d, j04Var, ew4Var);
            if (Objects.equals(this.d, c40.e)) {
                c40 c40Var = x10Var.a;
                this.d = c40Var;
                this.c.a(c40Var);
                b40 b40Var = this.c;
                d40 d40Var = new d40();
                d40Var.a = 0L;
                b40Var.b(d40Var.a());
                LinkedHashMap linkedHashMap = nd3.a;
                synchronized (nd3.class) {
                }
            }
            this.a.add(new u10(x10Var));
            this.i++;
            nd3.b();
            return x10Var;
        } catch (f40 e) {
            throw td4.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        t10 t10Var = new t10((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        g66 g66Var = new g66(it, t10Var);
        while (g66Var.hasNext()) {
            x10 x10Var = ((u10) g66Var.next()).a;
            nif.q(!x10Var.m);
            x10Var.g.j();
            x10Var.h.j();
            x10Var.d.clear();
            x10Var.b.clear();
            x10Var.c.clear();
            x10Var.m = true;
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
        }
        this.a.clear();
        ne3 ne3Var = this.b;
        ne3Var.a.clear();
        ne3Var.b = 0;
        c40 c40Var = c40.e;
        ne3Var.c = c40Var;
        ne3Var.d = -1;
        ne3Var.e = new le3[0];
        ne3Var.f = -9223372036854775807L;
        ne3Var.g = -1L;
        ne3Var.h = 0L;
        ne3Var.i = Long.MAX_VALUE;
        ne3Var.j = 0L;
        ne3Var.k = false;
        nd3.c();
        this.c.j();
        this.i = 0;
        this.g = g40.a;
        this.d = c40Var;
        this.h = false;
        nd3.c();
    }
}
