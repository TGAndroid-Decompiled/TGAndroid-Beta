package defpackage;

import j$.util.Objects;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
public final class jv7 {
    public final tk4 a;
    public final fld b;
    public final sp4 f;
    public long g;
    public long h;
    public long j;
    public long k;
    public long l;
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public final AtomicBoolean e = new AtomicBoolean(false);
    public boolean i = true;
    public gj9 m = gj9.a(0L, 0L);
    public long n = 0;

    public jv7(tk4 tk4Var, fld fldVar) {
        this.a = tk4Var;
        this.b = fldVar;
        sp4 sp4Var = new sp4((byte) 14, false);
        sp4Var.b = ByteBuffer.allocateDirect(0);
        this.f = sp4Var;
    }

    public final void a() {
        boolean z;
        if (this.i) {
            d();
            return;
        }
        ByteBuffer l = w11.l(this.c, this.b);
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
            tjf.q(z);
        }
        long j2 = this.l;
        tk4 tk4Var = this.a;
        tk4Var.a(j2);
        tk4Var.write(l);
        long j3 = remaining + j2;
        long longValue = ((Long) this.m.b.d()).longValue() - j3;
        if (longValue < 2147483647L) {
            z2 = true;
        }
        tjf.q(z2);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putInt((int) longValue);
        String str = swc.a;
        allocate.put("free".getBytes(StandardCharsets.UTF_8));
        allocate.flip();
        tk4Var.write(allocate);
        this.k = j2;
        f(j2 - this.j);
        this.m = gj9.a(Long.valueOf(j2), Long.valueOf(j2 + l.limit()));
        tk4Var.b.truncate(j3);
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
            g((clc) arrayList2.get(i));
            i++;
        }
        int i2 = 0;
        while (true) {
            arrayList = this.d;
            if (i2 >= arrayList.size()) {
                break;
            }
            g((clc) arrayList.get(i2));
            i2++;
        }
        if (this.e.get()) {
            a();
            if (!arrayList.isEmpty()) {
                byte[] bArr = new byte[8];
                for (int i3 = 7; i3 >= 0; i3--) {
                    bArr[i3] = 0;
                }
                kz6 kz6Var = new kz6("auxiliary.tracks.offset", bArr, 0, 78);
                fld fldVar = this.b;
                fldVar.b(kz6Var);
                ByteBuffer g = w11.g();
                fld fldVar2 = new fld((byte) 9);
                fldVar2.b((hv7) fldVar.e);
                fldVar2.b(new kz6("auxiliary.tracks.interleaved", new byte[]{1}, 0, 75));
                int size = arrayList.size();
                byte[] bArr2 = new byte[size + 2];
                bArr2[0] = 1;
                bArr2[1] = (byte) size;
                int i4 = 0;
                while (true) {
                    int i5 = 2;
                    if (i4 < size) {
                        clc clcVar = (clc) arrayList.get(i4);
                        int i6 = clcVar.b.h;
                        if (i6 != 1) {
                            if (i6 != 2) {
                                if (i6 == 3) {
                                    continue;
                                } else if (i6 == 4) {
                                    i5 = 3;
                                } else {
                                    rs7.g(clcVar.b.h, "Unsupported auxiliary track type ");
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
                        fldVar2.b(new kz6("auxiliary.tracks.map", bArr2, 0, 0));
                        ByteBuffer l = w11.l(arrayList, fldVar2);
                        long remaining = l.remaining() + g.remaining();
                        ByteBuffer allocate = ByteBuffer.allocate(16);
                        allocate.putInt(1);
                        String str = swc.a;
                        allocate.put("axte".getBytes(StandardCharsets.UTF_8));
                        allocate.putLong(remaining + 16);
                        allocate.flip();
                        ByteBuffer a = ihe.a(allocate, g, l);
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
                        fldVar.b(new kz6("auxiliary.tracks.length", bArr3, 0, 78));
                        a();
                        ((HashSet) fldVar.d).remove(kz6Var);
                        tk4 tk4Var = this.a;
                        FileChannel fileChannel = tk4Var.b;
                        long size2 = fileChannel.size();
                        byte[] bArr4 = new byte[8];
                        int i8 = 7;
                        while (i8 >= 0) {
                            bArr4[i8] = (byte) (size2 & j2);
                            size2 >>= 8;
                            i8--;
                            j = j;
                        }
                        fldVar.b(new kz6("auxiliary.tracks.offset", bArr4, 0, 78));
                        long size3 = fileChannel.size();
                        a();
                        if (size3 == fileChannel.size()) {
                            z = true;
                        }
                        tjf.q(z);
                        tk4Var.a(fileChannel.size());
                        tk4Var.write(a);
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
                e(Math.max(this.k + Math.min(1000000000L, Math.max(500000L, ((float) j2) * 0.2f)) + j, ((Long) this.m.b.d()).longValue()), w11.l(this.c, this.b));
            }
        }
    }

    public final void d() {
        ByteBuffer l = w11.l(this.c, this.b);
        int remaining = l.remaining();
        long j = this.h;
        long j2 = this.g;
        int i = ((l.remaining() + 8) > (j - j2) ? 1 : ((l.remaining() + 8) == (j - j2) ? 0 : -1));
        tk4 tk4Var = this.a;
        if (i <= 0) {
            tk4Var.a(j2);
            tk4Var.write(l);
            tk4Var.write(ihe.c("free", ByteBuffer.allocate((int) ((this.h - tk4Var.b.position()) - 8))));
        } else {
            this.i = false;
            long j3 = this.l;
            this.k = j3;
            tk4Var.a(j3);
            tk4Var.write(l);
            this.m = gj9.a(Long.valueOf(this.k), Long.valueOf(this.k + remaining));
            ByteBuffer c = ihe.c("free", ByteBuffer.allocate((int) ((this.h - this.g) - 8)));
            tk4Var.a(this.g);
            tk4Var.write(c);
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
        tjf.q(z);
        if (j >= this.k) {
            z2 = true;
        }
        tjf.q(z2);
        tk4 tk4Var = this.a;
        tk4Var.a(j);
        tk4Var.write(ihe.c("free", byteBuffer.duplicate()));
        long j2 = 8 + j;
        this.k = j2;
        f(j2 - this.j);
        this.m = gj9.a(Long.valueOf(j), Long.valueOf(j + byteBuffer.remaining()));
    }

    public final void f(long j) {
        tk4 tk4Var = this.a;
        tk4Var.a(this.j + 8);
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        allocate.flip();
        tk4Var.write(allocate);
    }

    public final void g(defpackage.clc r15) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jv7.g(clc):void");
    }

    public final void h(clc clcVar, ByteBuffer byteBuffer, v31 v31Var) {
        q68 q68Var;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        gx4 gx4Var = clcVar.b;
        String str = gx4Var.t;
        boolean z = false;
        if (gx4Var.w.isEmpty() && clcVar.j == null) {
            if (Objects.equals(str, "video/av01")) {
                ByteBuffer duplicate = byteBuffer.duplicate();
                ArrayList arrayList = new ArrayList();
                ArrayList b = mif.b(duplicate);
                int size = b.size();
                int i8 = 0;
                ByteBuffer byteBuffer2 = null;
                ByteBuffer byteBuffer3 = null;
                while (i8 < size) {
                    Object obj = b.get(i8);
                    i8++;
                    p68 p68Var = (p68) obj;
                    byte b2 = p68Var.a;
                    if (b2 == 5) {
                        arrayList.add(nfe.a(p68Var));
                    } else if (b2 == 1 && byteBuffer2 == null) {
                        byteBuffer2 = nfe.a(p68Var);
                        byteBuffer3 = ByteBuffer.allocate(4);
                        byteBuffer3.put((byte) -127);
                        try {
                            q68Var = new q68(p68Var);
                        } catch (o68 unused) {
                            q68Var = null;
                        }
                        tjf.l(q68Var, "No sequence header available.");
                        byteBuffer3.put((byte) ((q68Var.g << 5) | q68Var.h));
                        if (q68Var.i > 0) {
                            i = 128;
                        } else {
                            i = 0;
                        }
                        if (q68Var.l) {
                            i2 = 64;
                        } else {
                            i2 = 0;
                        }
                        int i9 = i | i2;
                        if (q68Var.m) {
                            i3 = 32;
                        } else {
                            i3 = 0;
                        }
                        int i10 = i9 | i3;
                        int i11 = 16;
                        if (q68Var.n) {
                            i4 = 16;
                        } else {
                            i4 = 0;
                        }
                        int i12 = i10 | i4;
                        if (q68Var.o) {
                            i5 = 8;
                        } else {
                            i5 = 0;
                        }
                        int i13 = i12 | i5;
                        if (q68Var.p) {
                            i6 = 4;
                        } else {
                            i6 = 0;
                        }
                        byteBuffer3.put((byte) (i13 | i6 | q68Var.q));
                        if (q68Var.j) {
                            i7 = q68Var.k & 15;
                        } else {
                            i7 = 0;
                            i11 = 0;
                        }
                        byteBuffer3.put((byte) (i11 | i7));
                        byteBuffer3.flip();
                    }
                }
                tjf.l(byteBuffer2, "No sequence header available.");
                ByteBuffer a = ihe.a(byteBuffer2, ihe.a((ByteBuffer[]) arrayList.toArray(new ByteBuffer[0])));
                tjf.l(byteBuffer3, "csdHeader is null.");
                clcVar.j = ihe.a(byteBuffer3, a).array();
            } else if (Objects.equals(str, "video/x-vnd.on2.vp9")) {
                clcVar.j = gp2.b(byteBuffer.duplicate());
            }
        }
        if (clcVar.k == -9223372036854775807L) {
            z = true;
        }
        tjf.e("Samples can not be written after writing a sample with MediaCodec.BUFFER_FLAG_END_OF_STREAM flag", z);
        int i14 = v31Var.b;
        long j = v31Var.a;
        int i15 = v31Var.c;
        if (i14 != 0 && byteBuffer.remaining() != 0) {
            if ((i15 & 1) > 0) {
                clcVar.i = true;
            }
            if (clcVar.i || !lt7.m(str)) {
                clcVar.f.addLast(new v31(j, byteBuffer.remaining(), i15));
                clcVar.g.addLast(byteBuffer);
            }
        } else if ((i15 & 4) != 0) {
            clcVar.k = j;
        }
        g(clcVar);
        if (this.c.contains(clcVar) && this.i && j - this.n >= 1000000) {
            d();
            this.n = j;
        }
    }
}
