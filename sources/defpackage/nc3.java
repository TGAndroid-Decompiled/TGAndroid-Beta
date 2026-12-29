package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
public final class nc3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public m40 c = m40.e;
    public int d = -1;
    public lc3[] e = new lc3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(m40 m40Var, long j) {
        c();
        c();
        m40 m40Var2 = this.c;
        if (m40Var.a == m40Var2.a && dug.a(m40Var) && dug.a(m40Var2)) {
            long s = lbf.s(m40Var.a, j - this.f);
            int i = this.b;
            this.b = i + 1;
            this.a.append(i, new mc3(this, m40Var, ck1.a(m40Var.b, this.c.b), s));
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            return i;
        }
        m40 m40Var3 = this.c;
        throw new p40("Can not add source. MixerFormat=" + m40Var3, m40Var);
    }

    public final lc3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new lc3(order, j, j + this.d);
    }

    public final void c() {
        wyh.p("Audio mixer is not configured.", !this.c.equals(m40.e));
    }

    public final void d(m40 m40Var) {
        wyh.p("Audio mixer already configured.", this.c.equals(m40.e));
        if (dug.a(m40Var)) {
            this.c = m40Var;
            this.d = (500 * m40Var.a) / 1000;
            this.f = 0L;
            LinkedHashMap linkedHashMap = nb3.a;
            synchronized (nb3.class) {
            }
            this.e = new lc3[]{b(0L), b(this.d)};
            this.g = Math.min(this.i, this.h + this.d);
            return;
        }
        throw new p40("Can not mix to this AudioFormat.", m40Var);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return q40.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((mc3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return q40.a;
        }
        lc3 lc3Var = this.e[0];
        long min = Math.min(j, lc3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) lc3Var.c).duplicate();
        duplicate.position(((int) (this.h - lc3Var.a)) * this.c.d).limit(((int) (min - lc3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == lc3Var.b) {
            lc3[] lc3VarArr = this.e;
            lc3 lc3Var2 = lc3VarArr[1];
            lc3VarArr[0] = lc3Var2;
            lc3VarArr[1] = b(lc3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = nb3.a;
        synchronized (nb3.class) {
        }
        if (!this.k && f()) {
            nb3.c();
            this.k = true;
        }
        return order;
    }

    public final boolean f() {
        c();
        long j = this.h;
        if (j < this.i) {
            if (j < this.j || this.a.size() != 0) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void g(int i, ByteBuffer byteBuffer) {
        boolean z;
        boolean z2;
        long j;
        c();
        if (byteBuffer.hasRemaining()) {
            SparseArray sparseArray = this.a;
            String str = lbf.a;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            wyh.p("Source not found.", z);
            mc3 mc3Var = (mc3) sparseArray.get(i);
            if (mc3Var.a < this.g) {
                long min = Math.min(mc3Var.a + (byteBuffer.remaining() / mc3Var.b.d), this.g);
                if (mc3Var.c.d) {
                    mc3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = mc3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    mc3Var.a(Math.min(min, j3), byteBuffer);
                    if (mc3Var.a == min) {
                        return;
                    }
                }
                lc3[] lc3VarArr = this.e;
                int length = lc3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    lc3 lc3Var = lc3VarArr[i2];
                    long j4 = mc3Var.a;
                    if (j4 >= lc3Var.b) {
                        j = min;
                    } else {
                        int i3 = ((int) (j4 - lc3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) lc3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, lc3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) lc3Var.c;
                        m40 m40Var = this.c;
                        if (min2 >= mc3Var.a) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        wyh.f(z2);
                        m40 m40Var2 = mc3Var.b;
                        ck1 ck1Var = mc3Var.c;
                        mc3Var.d.getClass();
                        j = min;
                        dug.c(byteBuffer, m40Var2, byteBuffer3, m40Var, ck1Var, (int) (min2 - mc3Var.a), true);
                        mc3Var.a = min2;
                        ((ByteBuffer) lc3Var.c).reset();
                        if (mc3Var.a == j) {
                            break;
                        }
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = nb3.a;
                synchronized (nb3.class) {
                }
            }
        }
    }
}
