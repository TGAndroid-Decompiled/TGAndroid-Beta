package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class ta7 implements y2a {
    public final j69 a;
    public final j69 b;
    public final ey3 c = new ey3((byte) 9, false);
    public final xb3 d = new xb3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public ta7(j69 j69Var, j69 j69Var2, et4 et4Var) {
        int i;
        this.a = j69Var;
        this.b = j69Var2;
        int i2 = et4Var.v;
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
    public final boolean d() {
        return this.a.d();
    }

    @Override
    public final void e() {
        this.a.e();
        if (!this.r) {
            this.b.e();
        }
    }

    @Override
    public final int o(long j) {
        return this.a.o(j);
    }

    @Override
    public final int p(ey3 ey3Var, xb3 xb3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(ey3Var, xb3Var, i);
        if (p == -4 && !xb3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = xb3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        xb3 xb3Var2 = this.d;
                        xb3Var2.clear();
                        j69 j69Var = this.b;
                        ey3 ey3Var2 = this.c;
                        int p2 = j69Var.p(ey3Var2, xb3Var2, 0);
                        if (p2 == -3) {
                            break;
                        } else if (p2 != -5) {
                            if (xb3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = xb3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = xb3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                xb3Var2.c();
                                et4 et4Var = (et4) ey3Var2.c;
                                if (et4Var != null) {
                                    List list = et4Var.w;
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
                                if (et4Var != null) {
                                    List list2 = et4Var.w;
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
                long j4 = xb3Var.e;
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
                    ByteBuffer byteBuffer2 = xb3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        xb3Var.f.clear();
                    } else {
                        xb3Var.f = ByteBuffer.allocate(length);
                    }
                    xb3Var.f.put(bArr5);
                    xb3Var.addFlag(268435456);
                    return p;
                }
            }
        }
        return p;
    }
}
