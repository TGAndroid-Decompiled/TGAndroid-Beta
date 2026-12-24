package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class ta7 implements t3a {
    public final c79 a;
    public final c79 b;
    public final fn4 c = new fn4((byte) 3, false);
    public final ic3 d = new ic3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public ta7(c79 c79Var, c79 c79Var2, is4 is4Var) {
        int i;
        this.a = c79Var;
        this.b = c79Var2;
        int i2 = is4Var.v;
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
    public final int o(long j) {
        return this.a.o(j);
    }

    @Override
    public final int r(fn4 fn4Var, ic3 ic3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int r = this.a.r(fn4Var, ic3Var, i);
        if (r == -4 && !ic3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = ic3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        ic3 ic3Var2 = this.d;
                        ic3Var2.clear();
                        c79 c79Var = this.b;
                        fn4 fn4Var2 = this.c;
                        int r2 = c79Var.r(fn4Var2, ic3Var2, 0);
                        if (r2 == -3) {
                            break;
                        } else if (r2 != -5) {
                            if (ic3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = ic3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = ic3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                ic3Var2.d();
                                is4 is4Var = (is4) fn4Var2.c;
                                if (is4Var != null) {
                                    List list = is4Var.w;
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
                                if (is4Var != null) {
                                    List list2 = is4Var.w;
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
                long j4 = ic3Var.e;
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
                    ByteBuffer byteBuffer2 = ic3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        ic3Var.f.clear();
                    } else {
                        ic3Var.f = ByteBuffer.allocate(length);
                    }
                    ic3Var.f.put(bArr5);
                    ic3Var.addFlag(268435456);
                    return r;
                }
            }
        }
        return r;
    }
}
