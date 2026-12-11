package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class q87 implements o0a {
    public final a49 a;
    public final a49 b;
    public final bq4 c = new bq4((byte) 2);
    public final zb3 d = new zb3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public q87(a49 a49Var, a49 a49Var2, sr4 sr4Var) {
        int i;
        this.a = a49Var;
        this.b = a49Var2;
        int i2 = sr4Var.v;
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
    public final void f() {
        this.a.f();
        if (!this.r) {
            this.b.f();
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
    public final int r(bq4 bq4Var, zb3 zb3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int r = this.a.r(bq4Var, zb3Var, i);
        if (r == -4 && !zb3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = zb3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        zb3 zb3Var2 = this.d;
                        zb3Var2.clear();
                        a49 a49Var = this.b;
                        bq4 bq4Var2 = this.c;
                        int r2 = a49Var.r(bq4Var2, zb3Var2, 0);
                        if (r2 == -3) {
                            break;
                        } else if (r2 != -5) {
                            if (zb3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = zb3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = zb3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                zb3Var2.c();
                                sr4 sr4Var = (sr4) bq4Var2.c;
                                if (sr4Var != null) {
                                    List list = sr4Var.w;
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
                                if (sr4Var != null) {
                                    List list2 = sr4Var.w;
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
                long j4 = zb3Var.e;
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
                    ByteBuffer byteBuffer2 = zb3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        zb3Var.f.clear();
                    } else {
                        zb3Var.f = ByteBuffer.allocate(length);
                    }
                    zb3Var.f.put(bArr5);
                    zb3Var.addFlag(268435456);
                    return r;
                }
            }
        }
        return r;
    }
}
