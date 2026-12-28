package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class po7 {
    public final vg4 a;
    public final ewf b;
    public final lb6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public ab9 m = ab9.a(0L, 0L);
    public long n = 0;

    public po7(vg4 vg4Var, ewf ewfVar) {
        this.a = vg4Var;
        this.b = ewfVar;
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
        ByteBuffer l = q01.l(this.c, this.b);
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
            evh.q(z);
        }
        long j2 = this.l;
        vg4 vg4Var = this.a;
        vg4Var.a(j2);
        vg4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        evh.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = t7f.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        vg4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = ab9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        vg4Var.b.truncate(j3);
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
            g((rwe) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((rwe) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                ts6 ts6Var = new ts6("auxiliary.tracks.offset", bArr, 0, 78);
                ewf ewfVar = this.b;
                ewfVar.d(ts6Var);
                ByteBuffer g = q01.g();
                ewf ewfVar2 = new ewf((byte) 10);
                ewfVar2.d((oo7) ewfVar.e);
                ewfVar2.d(new ts6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        rwe rweVar = (rwe) arrayList.get(i4);
                        int i6 = rweVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    yl7.i(rweVar.b.h, "Unsupported auxiliary track type ");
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
                        ewfVar2.d(new ts6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = q01.l(arrayList, ewfVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = t7f.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = osg.a(allocate, g, l);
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
                        ewfVar.d(new ts6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) ewfVar.d).remove(ts6Var);
                        vg4 vg4Var = this.a;
                        FileChannel fileChannel = vg4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        ewfVar.d(new ts6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        evh.q(z);
                        vg4Var.a(fileChannel.size());
                        vg4Var.write(a);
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
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), q01.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = q01.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        vg4 vg4Var = this.a;
        if (i <= 0) {
            vg4Var.a(j2);
            vg4Var.write(l);
            vg4Var.write(osg.c("free", ByteBuffer.allocate((int) ((this.h - vg4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            vg4Var.a(j3);
            vg4Var.write(l);
            this.m = ab9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = osg.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            vg4Var.a(this.g);
            vg4Var.write(c);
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
        evh.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        evh.q(z2);
        vg4 vg4Var = this.a;
        vg4Var.a(j);
        vg4Var.write(osg.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = ab9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        vg4 vg4Var = this.a;
        vg4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        vg4Var.write(allocate);
    }

    public final void g(defpackage.rwe r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.po7.g(rwe):void");
    }

    public final void h(rwe rweVar, ByteBuffer byteBuffer, p21 p21Var) {
        sz7 sz7Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        dt4 dt4Var = rweVar.b;
        String str = dt4Var.t;
        boolean z = false;
        if (dt4Var.w.isEmpty() && rweVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = uth.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    rz7 rz7Var = (rz7) obj;
                    byte b2 = rz7Var.a;
                    if (b2 == 5) {
                        arrayList.add(vqg.a(rz7Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = vqg.a(rz7Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            sz7Var = new sz7(rz7Var);
                        } catch (qz7 unused) {
                            sz7Var = null;
                        }
                        evh.l(sz7Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((sz7Var.g << 5) | sz7Var.h));
                        if (sz7Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (sz7Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (sz7Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (sz7Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (sz7Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (sz7Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | sz7Var.q));
                        if (sz7Var.j) {
                            i7 = sz7Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                evh.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = osg.a(byteBuffer2, osg.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                evh.l(byteBuffer3, "csdHeader is null.");
                rweVar.j = osg.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                rweVar.j = lm2.b(byteBuffer.duplicate());
            }
        }
        if (rweVar.k == -9223372036854775807L) {
            z = true;
        }
        evh.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = p21Var.b;
        long j = p21Var.a;
        int i15 = p21Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                rweVar.i = true;
            }
            if (rweVar.i || !sm7.m(str)) {
                rweVar.f.addLast(new p21(j, byteBuffer.remaining(), i15));
                rweVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            rweVar.k = j;
        }
        g(rweVar);
        if (this.c.contains(rweVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
