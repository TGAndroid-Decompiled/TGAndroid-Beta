package defpackage;

import android.util.SparseArray;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.LinkedHashMap;
public final class jf3 {
    public int b;
    public long h;
    public long j;
    public boolean k;
    public final SparseArray a = new SparseArray();
    public b50 c = b50.e;
    public int d = -1;
    public hf3[] e = new hf3[0];
    public long f = -9223372036854775807L;
    public long g = -1;
    public long i = Long.MAX_VALUE;

    public final int a(b50 b50Var, long j) {
        c();
        c();
        b50 b50Var2 = this.c;
        if (b50Var.a == b50Var2.a && yzf.a(b50Var) && yzf.a(b50Var2)) {
            long s = ghe.s(b50Var.a, j - this.f);
            int i = this.b;
            this.b = i + 1;
            this.a.append(i, new if3(this, b50Var, ml1.a(b50Var.b, this.c.b), s));
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
            return i;
        }
        b50 b50Var3 = this.c;
        throw new e50("Can not add source. MixerFormat=" + b50Var3, b50Var);
    }

    public final hf3 b(long j) {
        ByteBuffer order = ByteBuffer.allocateDirect(this.d * this.c.d).order(ByteOrder.nativeOrder());
        order.mark();
        return new hf3(order, j, j + this.d);
    }

    public final void c() {
        i4h.p("Audio mixer is not configured.", !this.c.equals(b50.e));
    }

    public final void d(b50 b50Var) {
        i4h.p("Audio mixer already configured.", this.c.equals(b50.e));
        if (yzf.a(b50Var)) {
            this.c = b50Var;
            this.d = (500 * b50Var.a) / 1000;
            this.f = 0L;
            LinkedHashMap linkedHashMap = je3.a;
            synchronized (je3.class) {
            }
            this.e = new hf3[]{b(0L), b(this.d)};
            this.g = Math.min(this.i, this.h + this.d);
            return;
        }
        throw new e50("Can not mix to this AudioFormat.", b50Var);
    }

    public final ByteBuffer e() {
        c();
        if (f()) {
            return f50.a;
        }
        long j = this.i;
        if (this.a.size() == 0) {
            j = Math.min(j, this.j);
        }
        for (int i = 0; i < this.a.size(); i++) {
            j = Math.min(j, ((if3) this.a.valueAt(i)).a);
        }
        if (j <= this.h) {
            return f50.a;
        }
        hf3 hf3Var = this.e[0];
        long min = Math.min(j, hf3Var.b);
        ByteBuffer duplicate = ((ByteBuffer) hf3Var.c).duplicate();
        duplicate.position(((int) (this.h - hf3Var.a)) * this.c.d).limit(((int) (min - hf3Var.a)) * this.c.d);
        ByteBuffer order = duplicate.slice().order(ByteOrder.nativeOrder());
        if (min == hf3Var.b) {
            hf3[] hf3VarArr = this.e;
            hf3 hf3Var2 = hf3VarArr[1];
            hf3VarArr[0] = hf3Var2;
            hf3VarArr[1] = b(hf3Var2.b);
        }
        this.h = min;
        this.g = Math.min(this.i, min + this.d);
        order.remaining();
        LinkedHashMap linkedHashMap = je3.a;
        synchronized (je3.class) {
        }
        if (!this.k && f()) {
            je3.c();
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
            String str = ghe.a;
            if (sparseArray.indexOfKey(i) >= 0) {
                z = true;
            } else {
                z = false;
            }
            i4h.p("Source not found.", z);
            if3 if3Var = (if3) sparseArray.get(i);
            if (if3Var.a < this.g) {
                long min = Math.min(if3Var.a + (byteBuffer.remaining() / if3Var.b.d), this.g);
                if (if3Var.c.d) {
                    if3Var.a(min, byteBuffer);
                    return;
                }
                long j2 = if3Var.a;
                long j3 = this.h;
                if (j2 < j3) {
                    if3Var.a(Math.min(min, j3), byteBuffer);
                    if (if3Var.a == min) {
                        return;
                    }
                }
                hf3[] hf3VarArr = this.e;
                int length = hf3VarArr.length;
                int i2 = 0;
                while (i2 < length) {
                    hf3 hf3Var = hf3VarArr[i2];
                    long j4 = if3Var.a;
                    if (j4 >= hf3Var.b) {
                        j = min;
                    } else {
                        int i3 = ((int) (j4 - hf3Var.a)) * this.c.d;
                        ByteBuffer byteBuffer2 = (ByteBuffer) hf3Var.c;
                        byteBuffer2.position(byteBuffer2.position() + i3);
                        long min2 = Math.min(min, hf3Var.b);
                        ByteBuffer byteBuffer3 = (ByteBuffer) hf3Var.c;
                        b50 b50Var = this.c;
                        if (min2 >= if3Var.a) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        i4h.f(z2);
                        b50 b50Var2 = if3Var.b;
                        ml1 ml1Var = if3Var.c;
                        if3Var.d.getClass();
                        j = min;
                        yzf.c(byteBuffer, b50Var2, byteBuffer3, b50Var, ml1Var, (int) (min2 - if3Var.a), true);
                        if3Var.a = min2;
                        ((ByteBuffer) hf3Var.c).reset();
                        if (if3Var.a == j) {
                            break;
                        }
                    }
                    i2++;
                    min = j;
                }
                LinkedHashMap linkedHashMap = je3.a;
                synchronized (je3.class) {
                }
            }
        }
    }
}
