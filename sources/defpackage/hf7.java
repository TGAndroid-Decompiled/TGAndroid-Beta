package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class hf7 implements o9a {
    public final ac9 a;
    public final ac9 b;
    public final bb4 c = new bb4((byte) 6, false);
    public final xd3 d = new xd3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public hf7(ac9 ac9Var, ac9 ac9Var2, ew4 ew4Var) {
        int i;
        this.a = ac9Var;
        this.b = ac9Var2;
        int i2 = ew4Var.v;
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
    public final int b(bb4 bb4Var, xd3 xd3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int b = this.a.b(bb4Var, xd3Var, i);
        if (b == -4 && !xd3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = xd3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        xd3 xd3Var2 = this.d;
                        xd3Var2.clear();
                        ac9 ac9Var = this.b;
                        bb4 bb4Var2 = this.c;
                        int b2 = ac9Var.b(bb4Var2, xd3Var2, 0);
                        if (b2 == -3) {
                            break;
                        } else if (b2 != -5) {
                            if (xd3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = xd3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = xd3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                xd3Var2.e();
                                ew4 ew4Var = (ew4) bb4Var2.c;
                                if (ew4Var != null) {
                                    List list = ew4Var.w;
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
                                if (ew4Var != null) {
                                    List list2 = ew4Var.w;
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
                long j4 = xd3Var.e;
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
                    ByteBuffer byteBuffer2 = xd3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        xd3Var.f.clear();
                    } else {
                        xd3Var.f = ByteBuffer.allocate(length);
                    }
                    xd3Var.f.put(bArr5);
                    xd3Var.addFlag(268435456);
                    return b;
                }
            }
        }
        return b;
    }

    @Override
    public final void g() {
        this.a.g();
        if (!this.r) {
            this.b.g();
        }
    }

    @Override
    public final boolean k() {
        return this.a.k();
    }

    @Override
    public final int p(long j) {
        return this.a.p(j);
    }
}
