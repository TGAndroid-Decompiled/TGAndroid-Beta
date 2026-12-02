package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class h77 implements ky9 {
    public final k19 a;
    public final k19 b;
    public final em4 c = new em4((byte) 3, false);
    public final rb3 d = new rb3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public h77(k19 k19Var, k19 k19Var2, dr4 dr4Var) {
        int i;
        this.a = k19Var;
        this.b = k19Var2;
        int i2 = dr4Var.v;
        if (i2 != -1) {
            i = i2 + 2;
        } else {
            i = 18;
        }
        this.f = i;
        this.n = -9223372036854775807L;
    }

    @Override
    public final int a() {
        return this.a.a();
    }

    @Override
    public final void g() {
        this.a.g();
        if (!this.r) {
            this.b.g();
        }
    }

    @Override
    public final boolean i() {
        return this.a.i();
    }

    @Override
    public final int m(long j) {
        return this.a.m(j);
    }

    @Override
    public final int p(em4 em4Var, rb3 rb3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(em4Var, rb3Var, i);
        if (p == -4 && !rb3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = rb3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        rb3 rb3Var2 = this.d;
                        rb3Var2.clear();
                        k19 k19Var = this.b;
                        em4 em4Var2 = this.c;
                        int p2 = k19Var.p(em4Var2, rb3Var2, 0);
                        if (p2 == -3) {
                            break;
                        } else if (p2 != -5) {
                            if (rb3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = rb3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = rb3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                rb3Var2.e();
                                dr4 dr4Var = (dr4) em4Var2.c;
                                if (dr4Var != null) {
                                    List list = dr4Var.w;
                                    z = z2;
                                    i2 = 0;
                                    for (int i4 = 0; i4 < list.size(); i4++) {
                                        i2 += ((byte[]) list.get(i4)).length;
                                    }
                                } else {
                                    z = z2;
                                    i2 = 0;
                                }
                                byte[] bArr3 = new byte[byteBuffer.remaining() + i2];
                                if (dr4Var != null) {
                                    List list2 = dr4Var.w;
                                    i3 = 0;
                                    for (int i5 = 0; i5 < list2.size(); i5++) {
                                        byte[] bArr4 = (byte[]) list2.get(i5);
                                        System.arraycopy(bArr4, 0, bArr3, i3, bArr4.length);
                                        i3 += bArr4.length;
                                    }
                                } else {
                                    i3 = 0;
                                }
                                byteBuffer.get(bArr3, i3, byteBuffer.remaining());
                                longSparseArray.put(j2, bArr3);
                                while (longSparseArray.size() > this.f) {
                                    longSparseArray.removeAt(0);
                                }
                            } else {
                                z = z2;
                            }
                            if (j2 > j) {
                                break;
                            }
                            z2 = z;
                            bArr2 = null;
                        }
                    }
                }
                long j4 = rb3Var.e;
                int size = longSparseArray.size() - 1;
                while (true) {
                    if (size >= 0) {
                        if (longSparseArray.keyAt(size) <= j4) {
                            bArr = (byte[]) longSparseArray.valueAt(size);
                            break;
                        }
                        size--;
                    } else {
                        bArr = null;
                        break;
                    }
                }
                if (bArr != null) {
                    this.h = bArr;
                }
                byte[] bArr5 = this.h;
                if (bArr5 != null) {
                    int length = bArr5.length;
                    ByteBuffer byteBuffer2 = rb3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        rb3Var.f.clear();
                    } else {
                        rb3Var.f = ByteBuffer.allocate(length);
                    }
                    rb3Var.f.put(bArr5);
                    rb3Var.addFlag(268435456);
                    return p;
                }
            }
        }
        return p;
    }
}
