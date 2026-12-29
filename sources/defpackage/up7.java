package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class up7 {
    public final wg4 a;
    public final zzf b;
    public final pb6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public tc9 m = tc9.a(0L, 0L);
    public long n = 0;

    public up7(wg4 wg4Var, zzf zzfVar) {
        this.a = wg4Var;
        this.b = zzfVar;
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
        ByteBuffer l = r01.l(this.c, this.b);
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
            wyh.q(z);
        }
        long j2 = this.l;
        wg4 wg4Var = this.a;
        wg4Var.a(j2);
        wg4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        wyh.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = lbf.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        wg4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = tc9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        wg4Var.b.truncate(j3);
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
            g((vze) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((vze) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                au6 au6Var = new au6("auxiliary.tracks.offset", bArr, 0, 78);
                zzf zzfVar = this.b;
                zzfVar.d(au6Var);
                ByteBuffer g = r01.g();
                zzf zzfVar2 = new zzf((byte) 10);
                zzfVar2.d((tp7) zzfVar.e);
                zzfVar2.d(new au6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        vze vzeVar = (vze) arrayList.get(i4);
                        int i6 = vzeVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    dn7.i(vzeVar.b.h, "Unsupported auxiliary track type ");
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
                        zzfVar2.d(new au6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = r01.l(arrayList, zzfVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = lbf.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = gwg.a(allocate, g, l);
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
                        zzfVar.d(new au6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) zzfVar.d).remove(au6Var);
                        wg4 wg4Var = this.a;
                        FileChannel fileChannel = wg4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        zzfVar.d(new au6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        wyh.q(z);
                        wg4Var.a(fileChannel.size());
                        wg4Var.write(a);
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
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), r01.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = r01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        wg4 wg4Var = this.a;
        if (i <= 0) {
            wg4Var.a(j2);
            wg4Var.write(l);
            wg4Var.write(gwg.c("free", ByteBuffer.allocate((int) ((this.h - wg4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            wg4Var.a(j3);
            wg4Var.write(l);
            this.m = tc9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = gwg.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            wg4Var.a(this.g);
            wg4Var.write(c);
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
        wyh.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        wyh.q(z2);
        wg4 wg4Var = this.a;
        wg4Var.a(j);
        wg4Var.write(gwg.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = tc9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        wg4 wg4Var = this.a;
        wg4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        wg4Var.write(allocate);
    }

    public final void g(defpackage.vze r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.up7.g(vze):void");
    }

    public final void h(vze vzeVar, ByteBuffer byteBuffer, q21 q21Var) {
        y08 y08Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        et4 et4Var = vzeVar.b;
        String str = et4Var.t;
        boolean z = false;
        if (et4Var.w.isEmpty() && vzeVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = nxh.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    x08 x08Var = (x08) obj;
                    byte b2 = x08Var.a;
                    if (b2 == 5) {
                        arrayList.add(mug.a(x08Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = mug.a(x08Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            y08Var = new y08(x08Var);
                        } catch (w08 unused) {
                            y08Var = null;
                        }
                        wyh.l(y08Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((y08Var.g << 5) | y08Var.h));
                        if (y08Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (y08Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (y08Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (y08Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (y08Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (y08Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | y08Var.q));
                        if (y08Var.j) {
                            i7 = y08Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                wyh.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = gwg.a(byteBuffer2, gwg.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                wyh.l(byteBuffer3, "csdHeader is null.");
                vzeVar.j = gwg.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                vzeVar.j = mm2.b(byteBuffer.duplicate());
            }
        }
        if (vzeVar.k == -9223372036854775807L) {
            z = true;
        }
        wyh.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = q21Var.b;
        long j = q21Var.a;
        int i15 = q21Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                vzeVar.i = true;
            }
            if (vzeVar.i || !xn7.m(str)) {
                vzeVar.f.addLast(new q21(j, byteBuffer.remaining(), i15));
                vzeVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            vzeVar.k = j;
        }
        g(vzeVar);
        if (this.c.contains(vzeVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
