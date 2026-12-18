package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
public final class ne3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public c40 c = c40.e;
    public int d = -1;
    public le3[] e = new le3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(c40 c40Var, long j) {
        c();
        c();
        c40 c40Var2 = this.c;
        if (c40Var.a == c40Var2.a && aee.a(c40Var) && aee.a(c40Var2)) {
            long s = ovc.s(c40Var.a, j - this.f);
            int i = this.b;
            this.b = i + 1;
            this.a.append(i, new me3(this, c40Var, tk1.a(c40Var.b, this.c.b), s));
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            return i;
        }
        c40 c40Var3 = this.c;
        throw new f40("Can not add source. MixerFormat=" + c40Var3, c40Var);
    }

    public final le3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new le3(order, j, j + this.d);
    }

    public final void c() {
        nif.p("Audio mixer is not configured.", !this.c.equals(c40.e));
    }

    public final void d(c40 c40Var) {
        nif.p("Audio mixer already configured.", this.c.equals(c40.e));
        if (aee.a(c40Var)) {
            this.c = c40Var;
            this.d = (500 * c40Var.a) / 1000;
            this.f = 0L;
            LinkedHashMap linkedHashMap = nd3.a;
            synchronized (nd3.class) {
            }
            this.e = new le3[]{b(0L), b(this.d)};
            this.g = Math.min(this.i, this.h + this.d);
            return;
        }
        throw new f40("Can not mix to this AudioFormat.", c40Var);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return g40.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((me3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return g40.a;
        }
        le3 le3Var = this.e[0];
        long min = Math.min(j, le3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) le3Var.c).duplicate();
        duplicate.position(((int) (this.h - le3Var.a)) * this.c.d).limit(((int) (min - le3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == le3Var.b) {
            le3[] le3VarArr = this.e;
            le3 le3Var2 = le3VarArr[1];
            le3VarArr[0] = le3Var2;
            le3VarArr[1] = b(le3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
        }
        if (!this.k && f()) {
            nd3.c();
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
            String str = ovc.a;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            nif.p("Source not found.", z);
            me3 me3Var = (me3) sparseArray.get(i);
            if (me3Var.a < this.g) {
                long min = Math.min(me3Var.a + (byteBuffer.remaining() / me3Var.b.d), this.g);
                if (me3Var.c.d) {
                    me3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = me3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    me3Var.a(Math.min(min, j3), byteBuffer);
                    if (me3Var.a == min) {
                        return;
                    }
                }
                le3[] le3VarArr = this.e;
                int length = le3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    le3 le3Var = le3VarArr[i2];
                    long j4 = me3Var.a;
                    if (j4 >= le3Var.b) {
                        j = min;
                    } else {
                        int i3 = ((int) (j4 - le3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) le3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, le3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) le3Var.c;
                        c40 c40Var = this.c;
                        if (min2 >= me3Var.a) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        nif.f(z2);
                        c40 c40Var2 = me3Var.b;
                        tk1 tk1Var = me3Var.c;
                        me3Var.d.getClass();
                        j = min;
                        aee.c(byteBuffer, c40Var2, byteBuffer3, c40Var, tk1Var, (int) (min2 - me3Var.a), true);
                        me3Var.a = min2;
                        ((ByteBuffer) le3Var.c).reset();
                        if (me3Var.a == j) {
                            break;
                        }
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = nd3.a;
                synchronized (nd3.class) {
                }
            }
        }
    }
}
