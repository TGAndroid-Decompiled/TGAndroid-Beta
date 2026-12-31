package defpackage;

import android.util.SparseArray;
import j$.util.Objects;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
public final class tn7 {
    public static final long t = pjf.X(500);
    public final String a;
    public final dig b;
    public final dig c;
    public final SparseArray d;
    public final qq4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public pn7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public tn7(String str, dig digVar, dig digVar2, int i, qq4 qq4Var) {
        boolean z;
        this.a = str;
        this.b = digVar;
        this.c = digVar2;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        a7i.f(z);
        this.m = i;
        if ((i == 0 && qq4Var == null) || (i == 1 && qq4Var != null)) {
            z2 = true;
        }
        a7i.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = qq4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static sn7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        sn7 sn7Var = (sn7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            sn7 sn7Var2 = (sn7) sparseArray.valueAt(i);
            if (sn7Var2.f < sn7Var.f) {
                sn7Var = sn7Var2;
            }
        }
        return sn7Var;
    }

    public final void a(qq4 qq4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = qq4Var.t;
        int h = rj7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        a7i.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            pq4 a = qq4Var.a();
            a.F = (qq4Var.G + this.r) % 360;
            qq4Var = new qq4(a);
            if (this.m == 1) {
                qq4 qq4Var2 = this.e;
                qq4Var2.getClass();
                boolean c = qq4Var.c(qq4Var2);
                List list = qq4Var.w;
                List list2 = qq4Var2.w;
                if (!c) {
                    if (Objects.equals(qq4Var2.t, "video/avc") && Objects.equals(qq4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
                        byte[] bArr = (byte[]) list2.get(0);
                        byte[] bArr2 = (byte[]) list.get(0);
                        if (7 < bArr.length && bArr.length == bArr2.length) {
                            int i3 = 0;
                            while (true) {
                                if (i3 < bArr.length) {
                                    if (i3 != 7 && bArr[i3] != bArr2[i3]) {
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = 0;
                                    while (true) {
                                        byte[] bArr3 = jpg.a;
                                        if (i4 < 4) {
                                            if (bArr[i4] != bArr3[i4]) {
                                                break;
                                            }
                                            i4++;
                                        } else if ((bArr[4] & 31) == 7 && bArr[5] != 0) {
                                            if (bArr2[7] < bArr[7]) {
                                                list = list2;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    list = null;
                }
                if (list != null) {
                    pq4 a2 = qq4Var.a();
                    a2.v = list;
                    qq4Var = new qq4(a2);
                } else {
                    throw new Exception("Switching to MUXER_MODE_APPEND will fail.");
                }
            }
        }
        if (this.m == 2) {
            if (h == 2) {
                if (this.d.indexOfKey(2) >= 0) {
                    z5 = true;
                }
                a7i.q(z5);
                qq4 qq4Var3 = ((sn7) this.d.get(2)).a;
                if (Objects.equals(qq4Var3.t, qq4Var.t)) {
                    if (qq4Var3.A == qq4Var.A) {
                        if (qq4Var3.B == qq4Var.B) {
                            if (qq4Var3.G == qq4Var.G) {
                                qq4 qq4Var4 = this.e;
                                qq4Var4.getClass();
                                if (!qq4Var.c(qq4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + qq4Var3.G + " != " + qq4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + qq4Var3.B + " != " + qq4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + qq4Var3.A + " != " + qq4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + qq4Var3.t + " != " + qq4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                a7i.q(z6);
                qq4 qq4Var5 = ((sn7) this.d.get(1)).a;
                if (Objects.equals(qq4Var5.t, qq4Var.t)) {
                    if (qq4Var5.N == qq4Var.N) {
                        if (qq4Var5.P == qq4Var.P) {
                            if (!qq4Var5.c(qq4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + qq4Var5.P + " != " + qq4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + qq4Var5.N + " != " + qq4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + qq4Var5.t + " != " + qq4Var.t);
            } else {
                return;
            }
        }
        int i5 = this.s;
        if (i5 > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        a7i.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        a7i.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        a7i.o(h, "There is already a track of type %s", !z4);
        pn7 pn7Var = this.l;
        if (pn7Var == null) {
            dig digVar = this.b;
            String str2 = this.a;
            Object obj = digVar.a;
            try {
                ld3 ld3Var = new ld3(new ns5(new ll7(new se4(new FileOutputStream(str2)))));
                this.l = ld3Var;
                pn7Var = ld3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        sn7 sn7Var = new sn7(pn7Var.k(qq4Var), qq4Var);
        if (h == 1 && (i = qq4Var.R) > 0) {
            this.q = pjf.g0(i, 1000000L, qq4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, sn7Var);
        pjf.M(h);
        LinkedHashMap linkedHashMap = y93.a;
        synchronized (y93.class) {
        }
        if (qq4Var.m != null) {
            while (true) {
                gj7[] gj7VarArr = qq4Var.m.a;
                if (i2 >= gj7VarArr.length) {
                    break;
                }
                this.l.g(gj7VarArr[i2]);
                i2++;
            }
        }
        if (this.d.size() == i5) {
            this.f = true;
        }
    }

    public final void b(int i) {
        boolean z = true;
        if (i != 0 || this.m != 1) {
            this.f = false;
            pn7 pn7Var = this.l;
            if (pn7Var != null) {
                try {
                    pn7Var.close();
                } catch (qn7 e) {
                    if (i == 1) {
                        String message = e.getMessage();
                        message.getClass();
                        if (message.equals("Failed to stop the MediaMuxer")) {
                            return;
                        }
                    }
                    throw e;
                }
            }
            if (i == 0) {
                long length = new File(this.a).length();
                if (length <= 0) {
                    length = -1;
                }
                c94 c94Var = ((dc3) this.c.a).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                a7i.d(length, "Invalid file size = %s", z);
                c94Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((ms5) this.b.a).a(rj7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tn7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
