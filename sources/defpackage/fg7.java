package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class fg7 implements caa {
    public final sc9 a;
    public final sc9 b;
    public final yi4 c = new yi4((byte) 5, false);
    public final ze3 d = new ze3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public fg7(sc9 sc9Var, sc9 sc9Var2, gx4 gx4Var) {
        int i;
        this.a = sc9Var;
        this.b = sc9Var2;
        int i2 = gx4Var.v;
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
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int o(long j) {
        return this.a.o(j);
    }

    @Override
    public final int r(yi4 yi4Var, ze3 ze3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int r = this.a.r(yi4Var, ze3Var, i);
        if (r == -4 && !ze3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ze3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ze3 ze3Var2 = this.d;
                        ze3Var2.clear();
                        sc9 sc9Var = this.b;
                        yi4 yi4Var2 = this.c;
                        int r2 = sc9Var.r(yi4Var2, ze3Var2, 0);
                        if (r2 == -3) {
                            break;
                        } else if (r2 != -5) {
                            if (ze3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ze3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ze3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                ze3Var2.c();
                                gx4 gx4Var = (gx4) yi4Var2.c;
                                if (gx4Var != null) {
                                    List list = gx4Var.w;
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
                                if (gx4Var != null) {
                                    List list2 = gx4Var.w;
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
                long j4 = ze3Var.e;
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
                    ByteBuffer byteBuffer2 = ze3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        ze3Var.f.clear();
                    } else {
                        ze3Var.f = ByteBuffer.allocate(length);
                    }
                    ze3Var.f.put(bArr5);
                    ze3Var.addFlag(268435456);
                    return r;
                }
            }
        }
        return r;
    }
}
