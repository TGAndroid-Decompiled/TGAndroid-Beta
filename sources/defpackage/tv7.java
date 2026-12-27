package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class tv7 {
    public final ok4 a;
    public final ira b;
    public final ph6 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public bk9 m = bk9.a(0L, 0L);
    public long n = 0;

    public tv7(ok4 ok4Var, ira iraVar) {
        this.a = ok4Var;
        this.b = iraVar;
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
        ByteBuffer l = s11.l(this.c, this.b);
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
            i4h.q(z);
        }
        long j2 = this.l;
        ok4 ok4Var = this.a;
        ok4Var.a(j2);
        ok4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        i4h.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = ghe.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        ok4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = bk9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        ok4Var.b.truncate(j3);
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
            g((q5e) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((q5e) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                rz6 rz6Var = new rz6("auxiliary.tracks.offset", bArr, 0, 78);
                ira iraVar = this.b;
                iraVar.c(rz6Var);
                ByteBuffer g = s11.g();
                ira iraVar2 = new ira((byte) 10);
                iraVar2.c((rv7) iraVar.e);
                iraVar2.c(new rz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        q5e q5eVar = (q5e) arrayList.get(i4);
                        int i6 = q5eVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    bt7.i(q5eVar.b.h, "Unsupported auxiliary track type ");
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
                        iraVar2.c(new rz6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = s11.l(arrayList, iraVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = ghe.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = x1g.a(allocate, g, l);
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
                        iraVar.c(new rz6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) iraVar.d).remove(rz6Var);
                        ok4 ok4Var = this.a;
                        FileChannel fileChannel = ok4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        iraVar.c(new rz6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        i4h.q(z);
                        ok4Var.a(fileChannel.size());
                        ok4Var.write(a);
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
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), s11.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = s11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        ok4 ok4Var = this.a;
        if (i <= 0) {
            ok4Var.a(j2);
            ok4Var.write(l);
            ok4Var.write(x1g.c("free", ByteBuffer.allocate((int) ((this.h - ok4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            ok4Var.a(j3);
            ok4Var.write(l);
            this.m = bk9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = x1g.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            ok4Var.a(this.g);
            ok4Var.write(c);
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
        i4h.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        i4h.q(z2);
        ok4 ok4Var = this.a;
        ok4Var.a(j);
        ok4Var.write(x1g.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = bk9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        ok4 ok4Var = this.a;
        ok4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        ok4Var.write(allocate);
    }

    public final void g(defpackage.q5e r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tv7.g(q5e):void");
    }

    public final void h(q5e q5eVar, ByteBuffer byteBuffer, r31 r31Var) {
        z68 z68Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        cx4 cx4Var = q5eVar.b;
        String str = cx4Var.t;
        boolean z = false;
        if (cx4Var.w.isEmpty() && q5eVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = b3h.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    y68 y68Var = (y68) obj;
                    byte b2 = y68Var.a;
                    if (b2 == 5) {
                        arrayList.add(c0g.a(y68Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = c0g.a(y68Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            z68Var = new z68(y68Var);
                        } catch (x68 unused) {
                            z68Var = null;
                        }
                        i4h.l(z68Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((z68Var.g << 5) | z68Var.h));
                        if (z68Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (z68Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (z68Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (z68Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (z68Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (z68Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | z68Var.q));
                        if (z68Var.j) {
                            i7 = z68Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                i4h.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = x1g.a(byteBuffer2, x1g.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                i4h.l(byteBuffer3, "csdHeader is null.");
                q5eVar.j = x1g.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                q5eVar.j = ap2.b(byteBuffer.duplicate());
            }
        }
        if (q5eVar.k == -9223372036854775807L) {
            z = true;
        }
        i4h.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = r31Var.b;
        long j = r31Var.a;
        int i15 = r31Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                q5eVar.i = true;
            }
            if (q5eVar.i || !vt7.m(str)) {
                q5eVar.f.addLast(new r31(j, byteBuffer.remaining(), i15));
                q5eVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            q5eVar.k = j;
        }
        g(q5eVar);
        if (this.c.contains(q5eVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
