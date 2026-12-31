package defpackage;

import java.nio.ByteBuffer;
public final class fdf extends xg0 {
    public int i;
    public int j;
    public boolean k;
    public int l;
    public byte[] m;
    public int n;
    public long o;

    @Override
    public final h40 a(h40 h40Var) {
        if (pjf.P(h40Var.c)) {
            this.k = true;
            if (this.i == 0 && this.j == 0) {
                return h40.e;
            }
            return h40Var;
        }
        throw new k40(h40Var);
    }

    @Override
    public final void b() {
        if (this.k) {
            this.k = false;
            int i = this.j;
            int i2 = this.b.d;
            this.m = new byte[i * i2];
            this.l = this.i * i2;
        }
        this.n = 0;
    }

    @Override
    public final void c() {
        int i;
        if (this.k) {
            if (this.n > 0) {
                this.o += i / this.b.d;
            }
            this.n = 0;
        }
    }

    @Override
    public final boolean d() {
        if (super.d() && this.n == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final ByteBuffer e() {
        int i;
        if (super.d() && (i = this.n) > 0) {
            l(i).put(this.m, 0, this.n).flip();
            this.n = 0;
        }
        return super.e();
    }

    @Override
    public final void g(ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        int limit = byteBuffer.limit();
        int i = limit - position;
        if (i != 0) {
            int min = Math.min(i, this.l);
            this.o += min / this.b.d;
            this.l -= min;
            byteBuffer.position(position + min);
            if (this.l > 0) {
                return;
            }
            int i2 = i - min;
            int length = (this.n + i2) - this.m.length;
            ByteBuffer l = l(length);
            int j = pjf.j(length, 0, this.n);
            l.put(this.m, 0, j);
            int j2 = pjf.j(length - j, 0, i2);
            byteBuffer.limit(byteBuffer.position() + j2);
            l.put(byteBuffer);
            byteBuffer.limit(limit);
            int i3 = i2 - j2;
            int i4 = this.n - j;
            this.n = i4;
            byte[] bArr = this.m;
            System.arraycopy(bArr, j, bArr, 0, i4);
            byteBuffer.get(this.m, this.n, i3);
            this.n += i3;
            l.flip();
        }
    }

    @Override
    public final long j(long j) {
        return Math.max(0L, j - pjf.e0(this.b.a, this.j + this.i));
    }

    @Override
    public final void k() {
        this.m = pjf.b;
    }
}
