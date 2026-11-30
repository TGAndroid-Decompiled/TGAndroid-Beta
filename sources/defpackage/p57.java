package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class p57 implements rw9 {
    public final pz8 a;
    public final pz8 b;
    public final ao4 c = new ao4((byte) 1, false);
    public final ea3 d = new ea3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public p57(pz8 pz8Var, pz8 pz8Var2, np4 np4Var) {
        int i;
        this.a = pz8Var;
        this.b = pz8Var2;
        int i2 = np4Var.v;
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
    public final int h(ao4 ao4Var, ea3 ea3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int h = this.a.h(ao4Var, ea3Var, i);
        if (h == -4 && !ea3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ea3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ea3 ea3Var2 = this.d;
                        ea3Var2.clear();
                        pz8 pz8Var = this.b;
                        ao4 ao4Var2 = this.c;
                        int h2 = pz8Var.h(ao4Var2, ea3Var2, 0);
                        if (h2 == -3) {
                            break;
                        } else if (h2 != -5) {
                            if (ea3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ea3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ea3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                ea3Var2.d();
                                np4 np4Var = (np4) ao4Var2.c;
                                if (np4Var != null) {
                                    List list = np4Var.w;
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
                                if (np4Var != null) {
                                    List list2 = np4Var.w;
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
                long j4 = ea3Var.e;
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
                    ByteBuffer byteBuffer2 = ea3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        ea3Var.f.clear();
                    } else {
                        ea3Var.f = ByteBuffer.allocate(length);
                    }
                    ea3Var.f.put(bArr5);
                    ea3Var.addFlag(268435456);
                    return h;
                }
            }
        }
        return h;
    }

    @Override
    public final boolean j() {
        return this.a.j();
    }

    @Override
    public final int n(long j) {
        return this.a.n(j);
    }
}
