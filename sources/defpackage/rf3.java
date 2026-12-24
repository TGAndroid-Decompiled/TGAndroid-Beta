package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
public final class rf3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public d50 c = d50.e;
    public int d = -1;
    public pf3[] e = new pf3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(d50 d50Var, long j) {
        c();
        c();
        d50 d50Var2 = this.c;
        if (d50Var.a == d50Var2.a && rge.a(d50Var) && rge.a(d50Var2)) {
            long s = ayc.s(d50Var.a, j - this.f);
            int i = this.b;
            this.b = i + 1;
            this.a.append(i, new qf3(this, d50Var, sl1.a(d50Var.b, this.c.b), s));
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
            return i;
        }
        d50 d50Var3 = this.c;
        throw new g50("Can not add source. MixerFormat=" + d50Var3, d50Var);
    }

    public final pf3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new pf3(order, j, j + this.d);
    }

    public final void c() {
        alf.p("Audio mixer is not configured.", !this.c.equals(d50.e));
    }

    public final void d(d50 d50Var) {
        alf.p("Audio mixer already configured.", this.c.equals(d50.e));
        if (rge.a(d50Var)) {
            this.c = d50Var;
            this.d = (500 * d50Var.a) / 1000;
            this.f = 0L;
            LinkedHashMap linkedHashMap = re3.a;
            synchronized (re3.class) {
            }
            this.e = new pf3[]{b(0L), b(this.d)};
            this.g = Math.min(this.i, this.h + this.d);
            return;
        }
        throw new g50("Can not mix to this AudioFormat.", d50Var);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return h50.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((qf3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return h50.a;
        }
        pf3 pf3Var = this.e[0];
        long min = Math.min(j, pf3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) pf3Var.c).duplicate();
        duplicate.position(((int) (this.h - pf3Var.a)) * this.c.d).limit(((int) (min - pf3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == pf3Var.b) {
            pf3[] pf3VarArr = this.e;
            pf3 pf3Var2 = pf3VarArr[1];
            pf3VarArr[0] = pf3Var2;
            pf3VarArr[1] = b(pf3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = re3.a;
        synchronized (re3.class) {
        }
        if (!this.k && f()) {
            re3.c();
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
            String str = ayc.a;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            alf.p("Source not found.", z);
            qf3 qf3Var = (qf3) sparseArray.get(i);
            if (qf3Var.a < this.g) {
                long min = Math.min(qf3Var.a + (byteBuffer.remaining() / qf3Var.b.d), this.g);
                if (qf3Var.c.d) {
                    qf3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = qf3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    qf3Var.a(Math.min(min, j3), byteBuffer);
                    if (qf3Var.a == min) {
                        return;
                    }
                }
                pf3[] pf3VarArr = this.e;
                int length = pf3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    pf3 pf3Var = pf3VarArr[i2];
                    long j4 = qf3Var.a;
                    if (j4 >= pf3Var.b) {
                        j = min;
                    } else {
                        int i3 = ((int) (j4 - pf3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) pf3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, pf3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) pf3Var.c;
                        d50 d50Var = this.c;
                        if (min2 >= qf3Var.a) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        alf.f(z2);
                        d50 d50Var2 = qf3Var.b;
                        sl1 sl1Var = qf3Var.c;
                        qf3Var.d.getClass();
                        j = min;
                        rge.c(byteBuffer, d50Var2, byteBuffer3, d50Var, sl1Var, (int) (min2 - qf3Var.a), true);
                        qf3Var.a = min2;
                        ((ByteBuffer) pf3Var.c).reset();
                        if (qf3Var.a == j) {
                            break;
                        }
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = re3.a;
                synchronized (re3.class) {
                }
            }
        }
    }
}
