package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class lu7 {
    public final rj4 a;
    public final zjd b;
    public final br4 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public mi9 m = mi9.a(0L, 0L);
    public long n = 0;

    public lu7(rj4 rj4Var, zjd zjdVar) {
        this.a = rj4Var;
        this.b = zjdVar;
        br4 br4Var = new br4((byte) 11, false);
        br4Var.b = ByteBuffer.allocateDirect(0);
        this.f = br4Var;
    }

    public final void a() {
        boolean z;
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = y01.l(this.c, this.b);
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
            nif.q(z);
        }
        long j2 = this.l;
        rj4 rj4Var = this.a;
        rj4Var.a(j2);
        rj4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        nif.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ovc.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        rj4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = mi9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        rj4Var.b.truncate(j3);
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
            g((ikc) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((ikc) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                oy6 oy6Var = new oy6("auxiliary.tracks.offset", bArr, 0, 78);
                zjd zjdVar = this.b;
                zjdVar.c(oy6Var);
                ByteBuffer g = y01.g();
                zjd zjdVar2 = new zjd((byte) 9);
                zjdVar2.c((ju7) zjdVar.e);
                zjdVar2.c(new oy6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        ikc ikcVar = (ikc) arrayList.get(i4);
                        int i6 = ikcVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    tr7.h(ikcVar.b.h, "Unsupported auxiliary track type ");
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
                        zjdVar2.c(new oy6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = y01.l(arrayList, zjdVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = ovc.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = wfe.a(allocate, g, l);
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
                        zjdVar.c(new oy6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) zjdVar.d).remove(oy6Var);
                        rj4 rj4Var = this.a;
                        FileChannel fileChannel = rj4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        zjdVar.c(new oy6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        nif.q(z);
                        rj4Var.a(fileChannel.size());
                        rj4Var.write(a);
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
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), y01.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = y01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        rj4 rj4Var = this.a;
        if (i <= 0) {
            rj4Var.a(j2);
            rj4Var.write(l);
            rj4Var.write(wfe.c("free", ByteBuffer.allocate((int) ((this.h - rj4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            rj4Var.a(j3);
            rj4Var.write(l);
            this.m = mi9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = wfe.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            rj4Var.a(this.g);
            rj4Var.write(c);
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
        nif.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        nif.q(z2);
        rj4 rj4Var = this.a;
        rj4Var.a(j);
        rj4Var.write(wfe.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = mi9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        rj4 rj4Var = this.a;
        rj4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        rj4Var.write(allocate);
    }

    public final void g(defpackage.ikc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lu7.g(ikc):void");
    }

    public final void h(ikc ikcVar, ByteBuffer byteBuffer, x21 x21Var) {
        p58 p58Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        ew4 ew4Var = ikcVar.b;
        String str = ew4Var.t;
        boolean z = false;
        if (ew4Var.w.isEmpty() && ikcVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = hhf.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    o58 o58Var = (o58) obj;
                    byte b2 = o58Var.a;
                    if (b2 == 5) {
                        arrayList.add(fee.a(o58Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = fee.a(o58Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            p58Var = new p58(o58Var);
                        } catch (n58 unused) {
                            p58Var = null;
                        }
                        nif.l(p58Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((p58Var.g << 5) | p58Var.h));
                        if (p58Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (p58Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (p58Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (p58Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (p58Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (p58Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | p58Var.q));
                        if (p58Var.j) {
                            i7 = p58Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                nif.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = wfe.a(byteBuffer2, wfe.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                nif.l(byteBuffer3, "csdHeader is null.");
                ikcVar.j = wfe.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                ikcVar.j = go2.b(byteBuffer.duplicate());
            }
        }
        if (ikcVar.k == -9223372036854775807L) {
            z = true;
        }
        nif.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = x21Var.b;
        long j = x21Var.a;
        int i15 = x21Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                ikcVar.i = true;
            }
            if (ikcVar.i || !ns7.m(str)) {
                ikcVar.f.addLast(new x21(j, byteBuffer.remaining(), i15));
                ikcVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            ikcVar.k = j;
        }
        g(ikcVar);
        if (this.c.contains(ikcVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
