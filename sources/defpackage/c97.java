package defpackage;

import android.util.LongSparseArray;
import java.nio.ByteBuffer;
import java.util.List;
public final class c97 implements x0a {
    public final l49 a;
    public final l49 b;
    public final dq4 c = new dq4((byte) 2);
    public final bc3 d = new bc3(1, 0);
    public final LongSparseArray e = new LongSparseArray();
    public final int f;
    public byte[] h;
    public long n;
    public boolean r;
    public boolean s;

    public c97(l49 l49Var, l49 l49Var2, ur4 ur4Var) {
        int i;
        this.a = l49Var;
        this.b = l49Var2;
        int i2 = ur4Var.v;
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
    public final int o(dq4 dq4Var, bc3 bc3Var, int i) {
        byte[] bArr;
        boolean z;
        int i2;
        int i3;
        int o = this.a.o(dq4Var, bc3Var, i);
        if (o == -4 && !bc3Var.isEndOfStream() && (i & 4) == 0) {
            boolean z2 = true;
            if ((i & 1) == 0 && !this.r) {
                long j = bc3Var.e;
                boolean z3 = this.s;
                byte[] bArr2 = null;
                LongSparseArray longSparseArray = this.e;
                if (!z3) {
                    while (true) {
                        bc3 bc3Var2 = this.d;
                        bc3Var2.clear();
                        l49 l49Var = this.b;
                        dq4 dq4Var2 = this.c;
                        int o2 = l49Var.o(dq4Var2, bc3Var2, 0);
                        if (o2 == -3) {
                            break;
                        } else if (o2 != -5) {
                            if (bc3Var2.isEndOfStream()) {
                                this.s = z2;
                                break;
                            }
                            long j2 = bc3Var2.e;
                            long j3 = this.n;
                            if (j3 != -9223372036854775807L && j2 < j3) {
                                this.r = z2;
                                longSparseArray.clear();
                                this.h = bArr2;
                            }
                            this.n = j2;
                            ByteBuffer byteBuffer = bc3Var2.c;
                            if (!this.r && byteBuffer != null) {
                                bc3Var2.c();
                                ur4 ur4Var = (ur4) dq4Var2.c;
                                if (ur4Var != null) {
                                    List list = ur4Var.w;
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
                                if (ur4Var != null) {
                                    List list2 = ur4Var.w;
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
                long j4 = bc3Var.e;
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
                    ByteBuffer byteBuffer2 = bc3Var.f;
                    if (byteBuffer2 != null && byteBuffer2.capacity() >= length) {
                        bc3Var.f.clear();
                    } else {
                        bc3Var.f = ByteBuffer.allocate(length);
                    }
                    bc3Var.f.put(bArr5);
                    bc3Var.addFlag(268435456);
                    return o;
                }
            }
        }
        return o;
    }
}
