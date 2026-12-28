package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
public final class e20 {
    public final l40 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final mc3 b = new mc3();
    public m40 d = m40.e;
    public ByteBuffer g = q40.a;

    public e20(chi chiVar, oh9 oh9Var) {
        this.c = new l40(oh9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        mc3 mc3Var = this.b;
        boolean z5 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    mc3Var.d(this.d);
                    this.e = true;
                } catch (p40 e) {
                    throw bb4.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                d20 d20Var = (d20) listIterator.next();
                if (d20Var.b == -1) {
                    g20 g20Var = d20Var.a;
                    if (g20Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            g20Var.j();
                            long j = g20Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                d20Var.b = Integer.MIN_VALUE;
                                this.i--;
                            } else {
                                d20Var.b = mc3Var.a(g20Var.a, j);
                            }
                        } catch (p40 e2) {
                            throw bb4.b(e2, "Unhandled format while adding source " + d20Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return q40.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                d20 d20Var2 = (d20) listIterator2.next();
                int i = d20Var2.b;
                mc3 mc3Var2 = this.b;
                mc3Var2.c();
                if (mc3Var2.a.indexOfKey(i) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                g20 g20Var2 = d20Var2.a;
                if (!z2) {
                    z3 = g20Var2.m;
                } else if (g20Var2.o()) {
                    mc3 mc3Var3 = this.b;
                    mc3Var3.c();
                    long j2 = mc3Var3.j;
                    SparseArray sparseArray = mc3Var3.a;
                    String str = t7f.a;
                    if (sparseArray.indexOfKey(i) >= 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    evh.p("Source not found.", z4);
                    mc3Var3.j = Math.max(j2, ((lc3) sparseArray.get(i)).a);
                    mc3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = mb3.a;
                    synchronized (mb3.class) {
                    }
                    if (!mc3Var3.k && mc3Var3.f()) {
                        mb3.c();
                        mc3Var3.k = true;
                    }
                    d20Var2.b = Integer.MIN_VALUE;
                    this.i--;
                    z3 = g20Var2.m;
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
                d20 d20Var3 = (d20) obj;
                int i3 = d20Var3.b;
                try {
                    this.b.g(i3, d20Var3.a.j());
                } catch (p40 e3) {
                    throw bb4.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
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
            l40 l40Var = this.c;
            if (z5) {
                l40Var.h();
            } else {
                l40Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        mb3.b();
        if (b() && !this.h) {
            mb3.c();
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
        l40 l40Var = this.c;
        if (l40Var.f()) {
            z = l40Var.e();
        }
        if (z && !this.h) {
            mb3.c();
            this.h = true;
        }
        return z;
    }

    public final g20 c(jy3 jy3Var, dt4 dt4Var) {
        boolean z;
        if (dt4Var.Q != -1) {
            z = true;
        } else {
            z = false;
        }
        evh.f(z);
        try {
            g20 g20Var = new g20(this.d, jy3Var, dt4Var);
            if (Objects.equals(this.d, m40.e)) {
                m40 m40Var = g20Var.a;
                this.d = m40Var;
                this.c.a(m40Var);
                l40 l40Var = this.c;
                n40 n40Var = new n40((byte) 0);
                n40Var.a = 0L;
                l40Var.b(n40Var.a());
                LinkedHashMap linkedHashMap = mb3.a;
                synchronized (mb3.class) {
                }
            }
            this.a.add(new d20(g20Var));
            this.i++;
            mb3.b();
            return g20Var;
        } catch (p40 e) {
            throw bb4.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        c20 c20Var = new c20((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        o16 o16Var = new o16(it, c20Var);
        while (o16Var.hasNext()) {
            g20 g20Var = ((d20) o16Var.next()).a;
            evh.q(!g20Var.m);
            g20Var.g.j();
            g20Var.h.j();
            g20Var.d.clear();
            g20Var.b.clear();
            g20Var.c.clear();
            g20Var.m = true;
            LinkedHashMap linkedHashMap = mb3.a;
            synchronized (mb3.class) {
            }
        }
        this.a.clear();
        mc3 mc3Var = this.b;
        mc3Var.a.clear();
        mc3Var.b = 0;
        m40 m40Var = m40.e;
        mc3Var.c = m40Var;
        mc3Var.d = -1;
        mc3Var.e = new kc3[0];
        mc3Var.f = -9223372036854775807L;
        mc3Var.g = -1L;
        mc3Var.h = 0L;
        mc3Var.i = Long.MAX_VALUE;
        mc3Var.j = 0L;
        mc3Var.k = false;
        mb3.c();
        this.c.j();
        this.i = 0;
        this.g = q40.a;
        this.d = m40Var;
        this.h = false;
        mb3.c();
    }
}
