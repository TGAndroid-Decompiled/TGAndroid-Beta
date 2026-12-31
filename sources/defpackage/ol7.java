package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class ol7 {
    public final se4 a;
    public final r7g b;
    public final b93 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public l79 m = l79.a(0L, 0L);
    public long n = 0;

    public ol7(se4 se4Var, r7g r7gVar) {
        this.a = se4Var;
        this.b = r7gVar;
        ?? obj = new Object();
        obj.a = ByteBuffer.allocateDirect(0);
        this.f = obj;
    }

    public final void a() {
        boolean z;
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = g01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = remaining + 8;
        boolean z2 = false;
        if (this.k - this.l < j) {
            e(((Long) this.m.b.d()).longValue() + j, l);
            if (this.k - this.l >= j) {
                z = true;
            } else {
                z = false;
            }
            a7i.q(z);
        }
        long j2 = this.l;
        se4 se4Var = this.a;
        se4Var.a(j2);
        se4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        a7i.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = pjf.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        se4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = l79.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        se4Var.b.truncate(j3);
    }

    public final void b() {
        ArrayList arrayList;
        long j;
        long j2;
        boolean z = false;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = this.c;
            if (i >= arrayList2.size()) {
                break;
            }
            g((d8f) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((d8f) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                eq6 eq6Var = new eq6("auxiliary.tracks.offset", bArr, 0, 78);
                r7g r7gVar = this.b;
                r7gVar.e(eq6Var);
                ByteBuffer g = g01.g();
                r7g r7gVar2 = new r7g((byte) 10);
                r7gVar2.e((nl7) r7gVar.d);
                r7gVar2.e(new eq6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        d8f d8fVar = (d8f) arrayList.get(i4);
                        int i6 = d8fVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    xi7.i(d8fVar.b.h, "Unsupported auxiliary track type ");
                                    return;
                                }
                            } else {
                                i5 = 1;
                            }
                        } else {
                            i5 = 0;
                        }
                        bArr2[i4 + 2] = (byte) i5;
                        i4++;
                    } else {
                        r7gVar2.e(new eq6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = g01.l(arrayList, r7gVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = pjf.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = f4h.a(allocate, g, l);
                        long remaining2 = a.remaining();
                        char c = '\b';
                        byte[] bArr3 = new byte[8];
                        int i7 = 7;
                        while (true) {
                            j = 255;
                            if (i7 < 0) {
                                break;
                            }
                            bArr3[i7] = (byte) (255 & remaining2);
                            remaining2 >>= c;
                            i7--;
                            c = '\b';
                        }
                        r7gVar.e(new eq6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) r7gVar.c).remove(eq6Var);
                        se4 se4Var = this.a;
                        FileChannel fileChannel = se4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        r7gVar.e(new eq6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        a7i.q(z);
                        se4Var.a(fileChannel.size());
                        se4Var.write(a);
                        return;
                    }
                }
            }
        }
    }

    public final void c(long j) {
        if (!this.i) {
            long j2 = this.l;
            if (j2 + j >= this.k) {
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), g01.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = g01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        se4 se4Var = this.a;
        if (i <= 0) {
            se4Var.a(j2);
            se4Var.write(l);
            se4Var.write(f4h.c("free", ByteBuffer.allocate((int) ((this.h - se4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            se4Var.a(j3);
            se4Var.write(l);
            this.m = l79.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = f4h.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            se4Var.a(this.g);
            se4Var.write(c);
        }
        f(this.l - this.j);
    }

    public final void e(long j, ByteBuffer byteBuffer) {
        boolean z;
        boolean z2 = false;
        if (j >= ((Long) this.m.b.d()).longValue()) {
            z = true;
        } else {
            z = false;
        }
        a7i.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        a7i.q(z2);
        se4 se4Var = this.a;
        se4Var.a(j);
        se4Var.write(f4h.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = l79.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        se4 se4Var = this.a;
        se4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        se4Var.write(allocate);
    }

    public final void g(defpackage.d8f r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ol7.g(d8f):void");
    }

    public final void h(d8f d8fVar, ByteBuffer byteBuffer, e21 e21Var) {
        rw7 rw7Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        qq4 qq4Var = d8fVar.b;
        String str = qq4Var.t;
        boolean z = false;
        if (qq4Var.w.isEmpty() && d8fVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = u5i.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    qw7 qw7Var = (qw7) obj;
                    byte b2 = qw7Var.a;
                    if (b2 == 5) {
                        arrayList.add(e2h.a(qw7Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = e2h.a(qw7Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            rw7Var = new rw7(qw7Var);
                        } catch (pw7 unused) {
                            rw7Var = null;
                        }
                        a7i.l(rw7Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((rw7Var.g << 5) | rw7Var.h));
                        if (rw7Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (rw7Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (rw7Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (rw7Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (rw7Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (rw7Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | rw7Var.q));
                        if (rw7Var.j) {
                            i7 = rw7Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                a7i.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = f4h.a(byteBuffer2, f4h.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                a7i.l(byteBuffer3, "csdHeader is null.");
                d8fVar.j = f4h.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                d8fVar.j = zk2.b(byteBuffer.duplicate());
            }
        }
        if (d8fVar.k == -9223372036854775807L) {
            z = true;
        }
        a7i.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = e21Var.b;
        long j = e21Var.a;
        int i15 = e21Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                d8fVar.i = true;
            }
            if (d8fVar.i || !rj7.m(str)) {
                d8fVar.f.addLast(new e21(j, byteBuffer.remaining(), i15));
                d8fVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            d8fVar.k = j;
        }
        g(d8fVar);
        if (this.c.contains(d8fVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
