package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.ListIterator;
public final class t20 {
    public final a50 c;
    public boolean e;
    public boolean f;
    public boolean h;
    public int i;
    public final ArrayList a = new ArrayList();
    public final jf3 b = new jf3();
    public b50 d = b50.e;
    public ByteBuffer g = f50.a;

    public t20(ihh ihhVar, tq9 tq9Var) {
        this.c = new a50(tq9Var);
    }

    public final ByteBuffer a() {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        jf3 jf3Var = this.b;
        boolean z5 = false;
        if (this.f) {
            z = true;
        } else {
            if (!this.e) {
                try {
                    jf3Var.d(this.d);
                    this.e = true;
                } catch (e50 e) {
                    throw qe4.b(e, "Error while configuring mixer");
                }
            }
            this.f = true;
            ListIterator listIterator = this.a.listIterator();
            while (listIterator.hasNext()) {
                s20 s20Var = (s20) listIterator.next();
                if (s20Var.b == -1) {
                    v20 v20Var = s20Var.a;
                    if (v20Var.m) {
                        listIterator.remove();
                        this.i--;
                    } else {
                        try {
                            v20Var.j();
                            long j = v20Var.e.get();
                            if (j == -9223372036854775807L) {
                                this.f = false;
                            } else if (j == Long.MIN_VALUE) {
                                s20Var.b = Integer.MIN_VALUE;
                                this.i--;
                            } else {
                                s20Var.b = jf3Var.a(v20Var.a, j);
                            }
                        } catch (e50 e2) {
                            throw qe4.b(e2, "Unhandled format while adding source " + s20Var.b);
                        }
                    }
                }
            }
            z = this.f;
        }
        if (!z) {
            return f50.a;
        }
        if (!this.b.f()) {
            ListIterator listIterator2 = this.a.listIterator();
            while (listIterator2.hasNext()) {
                s20 s20Var2 = (s20) listIterator2.next();
                int i = s20Var2.b;
                jf3 jf3Var2 = this.b;
                jf3Var2.c();
                if (jf3Var2.a.indexOfKey(i) >= 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                v20 v20Var2 = s20Var2.a;
                if (!z2) {
                    z3 = v20Var2.m;
                } else if (v20Var2.o()) {
                    jf3 jf3Var3 = this.b;
                    jf3Var3.c();
                    long j2 = jf3Var3.j;
                    SparseArray sparseArray = jf3Var3.a;
                    String str = ghe.a;
                    if (sparseArray.indexOfKey(i) >= 0) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    i4h.p("Source not found.", z4);
                    jf3Var3.j = Math.max(j2, ((if3) sparseArray.get(i)).a);
                    jf3Var3.a.delete(i);
                    LinkedHashMap linkedHashMap = je3.a;
                    synchronized (je3.class) {
                    }
                    if (!jf3Var3.k && jf3Var3.f()) {
                        je3.c();
                        jf3Var3.k = true;
                    }
                    s20Var2.b = Integer.MIN_VALUE;
                    this.i--;
                    z3 = v20Var2.m;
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
                s20 s20Var3 = (s20) obj;
                int i3 = s20Var3.b;
                try {
                    this.b.g(i3, s20Var3.a.j());
                } catch (e50 e3) {
                    throw qe4.b(e3, "AudioGraphInput (sourceId=" + i3 + ") reconfiguration");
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
            a50 a50Var = this.c;
            if (z5) {
                a50Var.h();
            } else {
                a50Var.i(this.g);
            }
            byteBuffer = this.c.d();
        }
        byteBuffer.position();
        byteBuffer.remaining();
        je3.b();
        if (b() && !this.h) {
            je3.c();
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
        a50 a50Var = this.c;
        if (a50Var.f()) {
            z = a50Var.e();
        }
        if (z && !this.h) {
            je3.c();
            this.h = true;
        }
        return z;
    }

    public final v20 c(l14 l14Var, cx4 cx4Var) {
        boolean z;
        if (cx4Var.Q != -1) {
            z = true;
        } else {
            z = false;
        }
        i4h.f(z);
        try {
            v20 v20Var = new v20(this.d, l14Var, cx4Var);
            if (Objects.equals(this.d, b50.e)) {
                b50 b50Var = v20Var.a;
                this.d = b50Var;
                this.c.a(b50Var);
                a50 a50Var = this.c;
                c50 c50Var = new c50((byte) 0);
                c50Var.a = 0L;
                a50Var.b(c50Var.a());
                LinkedHashMap linkedHashMap = je3.a;
                synchronized (je3.class) {
                }
            }
            this.a.add(new s20(v20Var));
            this.i++;
            je3.b();
            return v20Var;
        } catch (e50 e) {
            throw qe4.b(e, "Error while registering input " + this.a.size());
        }
    }

    public final void d() {
        ArrayList arrayList = this.a;
        r20 r20Var = new r20((byte) 0);
        Iterator it = arrayList.iterator();
        it.getClass();
        g76 g76Var = new g76(it, r20Var);
        while (g76Var.hasNext()) {
            v20 v20Var = ((s20) g76Var.next()).a;
            i4h.q(!v20Var.m);
            v20Var.g.j();
            v20Var.h.j();
            v20Var.d.clear();
            v20Var.b.clear();
            v20Var.c.clear();
            v20Var.m = true;
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
        }
        this.a.clear();
        jf3 jf3Var = this.b;
        jf3Var.a.clear();
        jf3Var.b = 0;
        b50 b50Var = b50.e;
        jf3Var.c = b50Var;
        jf3Var.d = -1;
        jf3Var.e = new hf3[0];
        jf3Var.f = -9223372036854775807L;
        jf3Var.g = -1L;
        jf3Var.h = 0L;
        jf3Var.i = Long.MAX_VALUE;
        jf3Var.j = 0L;
        jf3Var.k = false;
        je3.c();
        this.c.j();
        this.i = 0;
        this.g = f50.a;
        this.d = b50Var;
        this.h = false;
        je3.c();
    }
}
