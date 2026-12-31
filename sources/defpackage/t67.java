package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class t67 implements ax9 {
    public final c19 a;
    public final c19 b;
    public final oj3 c = new oj3((byte) 11, false);
    public final ia3 d = new ia3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public t67(c19 c19Var, c19 c19Var2, qq4 qq4Var) {
        int i;
        this.a = c19Var;
        this.b = c19Var2;
        int i2 = qq4Var.v;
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
    public final void c() {
        this.a.c();
        if (!this.r) {
            this.b.c();
        }
    }

    @Override
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int n(long j) {
        return this.a.n(j);
    }

    @Override
    public final int p(oj3 oj3Var, ia3 ia3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(oj3Var, ia3Var, i);
        if (p == -4 && !ia3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ia3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ia3 ia3Var2 = this.d;
                        ia3Var2.clear();
                        c19 c19Var = this.b;
                        oj3 oj3Var2 = this.c;
                        int p2 = c19Var.p(oj3Var2, ia3Var2, 0);
                        if (p2 == -3) {
                            break;
                        } else if (p2 != -5) {
                            if (ia3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ia3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ia3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                ia3Var2.c();
                                qq4 qq4Var = (qq4) oj3Var2.c;
                                if (qq4Var != null) {
                                    List list = qq4Var.w;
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
                                if (qq4Var != null) {
                                    List list2 = qq4Var.w;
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
                long j4 = ia3Var.e;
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
                    ByteBuffer byteBuffer2 = ia3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        ia3Var.f.clear();
                    } else {
                        ia3Var.f = ByteBuffer.allocate(length);
                    }
                    ia3Var.f.put(bArr5);
                    ia3Var.addFlag(268435456);
                    return p;
                }
            }
        }
        return p;
    }
}
