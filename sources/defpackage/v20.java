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
    public final pf3 b = new pf3();
    public d50 d = d50.e;
    public ByteBuffer g = h50.a;

    public v20(twf twfVar, zp9 zp9Var) {
        this.c = new c50(zp9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        pf3 pf3Var = this.b;
        boolean z5 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    pf3Var.d(this.d);
                    this.e = true;
                } catch (g50 e) {
                    throw ve4.b(e, "Error while configuring mixer");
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
                                u20Var.b = pf3Var.a(x20Var.a, j);
                            }
                        } catch (g50 e2) {
                            throw ve4.b(e2, "Unhandled format while adding source " + u20Var.b);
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
                pf3 pf3Var2 = this.b;
                pf3Var2.c();
                if (pf3Var2.a.indexOfKey(i) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                x20 x20Var2 = u20Var2.a;
                if (!z2) {
                    z3 = x20Var2.m;
                } else if (x20Var2.o()) {
                    pf3 pf3Var3 = this.b;
                    pf3Var3.c();
                    long j2 = pf3Var3.j;
                    SparseArray sparseArray = pf3Var3.a;
                    String str = swc.a;
                    if (sparseArray.indexOfKey(i) >= 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    tjf.p("Source not found.", z4);
                    pf3Var3.j = Math.max(j2, ((of3) sparseArray.get(i)).a);
                    pf3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = pe3.a;
                    synchronized (pe3.class) {
                    }
                    if (!pf3Var3.k && pf3Var3.f()) {
                        pe3.c();
                        pf3Var3.k = true;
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
                    throw ve4.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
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
        pe3.b();
        if (b() && !this.h) {
            pe3.c();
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
            pe3.c();
            this.h = true;
        }
        return z;
    }

    public final x20 c(o14 o14Var, gx4 gx4Var) {
        boolean z;
        if (gx4Var.Q != -1) {
            z = true;
        } else {
            z = false;
        }
        tjf.f(z);
        try {
            x20 x20Var = new x20(this.d, o14Var, gx4Var);
            if (Objects.equals(this.d, d50.e)) {
                d50 d50Var = x20Var.a;
                this.d = d50Var;
                this.c.a(d50Var);
                c50 c50Var = this.c;
                e50 e50Var = new e50();
                e50Var.a = 0L;
                c50Var.b(e50Var.a());
                LinkedHashMap linkedHashMap = pe3.a;
                synchronized (pe3.class) {
                }
            }
            this.a.add(new u20(x20Var));
            this.i++;
            pe3.b();
            return x20Var;
        } catch (g50 e) {
            throw ve4.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        t20 t20Var = new t20((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        l76 l76Var = new l76(it, t20Var);
        while (l76Var.hasNext()) {
            x20 x20Var = ((u20) l76Var.next()).a;
            tjf.q(!x20Var.m);
            x20Var.g.j();
            x20Var.h.j();
            x20Var.d.clear();
            x20Var.b.clear();
            x20Var.c.clear();
            x20Var.m = true;
            LinkedHashMap linkedHashMap = pe3.a;
            synchronized (pe3.class) {
            }
        }
        this.a.clear();
        pf3 pf3Var = this.b;
        pf3Var.a.clear();
        pf3Var.b = 0;
        d50 d50Var = d50.e;
        pf3Var.c = d50Var;
        pf3Var.d = -1;
        pf3Var.e = new nf3[0];
        pf3Var.f = -9223372036854775807L;
        pf3Var.g = -1L;
        pf3Var.h = 0L;
        pf3Var.i = Long.MAX_VALUE;
        pf3Var.j = 0L;
        pf3Var.k = false;
        pe3.c();
        this.c.j();
        this.i = 0;
        this.g = h50.a;
        this.d = d50Var;
        this.h = false;
        pe3.c();
    }
}
