package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class n97 implements f1a {
    public final r49 a;
    public final r49 b;
    public final dy3 c = new dy3((byte) 9, false);
    public final wb3 d = new wb3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public n97(r49 r49Var, r49 r49Var2, dt4 dt4Var) {
        int i;
        this.a = r49Var;
        this.b = r49Var2;
        int i2 = dt4Var.v;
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
    public final int p(dy3 dy3Var, wb3 wb3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int p = this.a.p(dy3Var, wb3Var, i);
        if (p == -4 && !wb3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = wb3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        wb3 wb3Var2 = this.d;
                        wb3Var2.clear();
                        r49 r49Var = this.b;
                        dy3 dy3Var2 = this.c;
                        int p2 = r49Var.p(dy3Var2, wb3Var2, 0);
                        if (p2 == -3) {
                            break;
                        } else if (p2 != -5) {
                            if (wb3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = wb3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = wb3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                wb3Var2.c();
                                dt4 dt4Var = (dt4) dy3Var2.c;
                                if (dt4Var != null) {
                                    List list = dt4Var.w;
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
                                if (dt4Var != null) {
                                    List list2 = dt4Var.w;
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
                long j4 = wb3Var.e;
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
                    ByteBuffer byteBuffer2 = wb3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        wb3Var.f.clear();
                    } else {
                        wb3Var.f = ByteBuffer.allocate(length);
                    }
                    wb3Var.f.put(bArr5);
                    wb3Var.addFlag(268435456);
                    return p;
                }
            }
        }
        return p;
    }
}
