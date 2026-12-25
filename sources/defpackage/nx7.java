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
public final class nx7 {
    public static final long t = swc.X(500);
    public final String a;
    public final ci3 b;
    public final m3a c;
    public final SparseArray d;
    public final gx4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public jx7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public nx7(String str, ci3 ci3Var, m3a m3aVar, int i, gx4 gx4Var) {
        boolean z;
        this.a = str;
        this.b = ci3Var;
        this.c = m3aVar;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        tjf.f(z);
        this.m = i;
        if ((i == 0 && gx4Var == null) || (i == 1 && gx4Var != null)) {
            z2 = true;
        }
        tjf.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = gx4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static mx7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        mx7 mx7Var = (mx7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            mx7 mx7Var2 = (mx7) sparseArray.valueAt(i);
            if (mx7Var2.f < mx7Var.f) {
                mx7Var = mx7Var2;
            }
        }
        return mx7Var;
    }

    public final void a(gx4 gx4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = gx4Var.t;
        int h = lt7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        tjf.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            fx4 a = gx4Var.a();
            a.F = (gx4Var.G + this.r) % 360;
            gx4Var = new gx4(a);
            if (this.m == 1) {
                gx4 gx4Var2 = this.e;
                gx4Var2.getClass();
                boolean c = gx4Var.c(gx4Var2);
                List list = gx4Var.w;
                List list2 = gx4Var2.w;
                if (!c) {
                    if (Objects.equals(gx4Var2.t, "video/avc") && Objects.equals(gx4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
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
                                        byte[] bArr3 = b3e.a;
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
                    fx4 a2 = gx4Var.a();
                    a2.v = list;
                    gx4Var = new gx4(a2);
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
                tjf.q(z5);
                gx4 gx4Var3 = ((mx7) this.d.get(2)).a;
                if (Objects.equals(gx4Var3.t, gx4Var.t)) {
                    if (gx4Var3.A == gx4Var.A) {
                        if (gx4Var3.B == gx4Var.B) {
                            if (gx4Var3.G == gx4Var.G) {
                                gx4 gx4Var4 = this.e;
                                gx4Var4.getClass();
                                if (!gx4Var.c(gx4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + gx4Var3.G + " != " + gx4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + gx4Var3.B + " != " + gx4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + gx4Var3.A + " != " + gx4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + gx4Var3.t + " != " + gx4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                tjf.q(z6);
                gx4 gx4Var5 = ((mx7) this.d.get(1)).a;
                if (Objects.equals(gx4Var5.t, gx4Var.t)) {
                    if (gx4Var5.N == gx4Var.N) {
                        if (gx4Var5.P == gx4Var.P) {
                            if (!gx4Var5.c(gx4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + gx4Var5.P + " != " + gx4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + gx4Var5.N + " != " + gx4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + gx4Var5.t + " != " + gx4Var.t);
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
        tjf.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        tjf.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        tjf.o(h, "There is already a track of type %s", !z4);
        jx7 jx7Var = this.l;
        if (jx7Var == null) {
            ci3 ci3Var = this.b;
            String str2 = this.a;
            Object obj = ci3Var.a;
            try {
                di3 di3Var = new di3(new p16(new fv7(new tk4(new FileOutputStream(str2)))));
                this.l = di3Var;
                jx7Var = di3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        mx7 mx7Var = new mx7(jx7Var.k(gx4Var), gx4Var);
        if (h == 1 && (i = gx4Var.R) > 0) {
            this.q = swc.g0(i, 1000000L, gx4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, mx7Var);
        swc.M(h);
        LinkedHashMap linkedHashMap = pe3.a;
        synchronized (pe3.class) {
        }
        if (gx4Var.m != null) {
            while (true) {
                at7[] at7VarArr = gx4Var.m.a;
                if (i2 >= at7VarArr.length) {
                    break;
                }
                this.l.g(at7VarArr[i2]);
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
            jx7 jx7Var = this.l;
            if (jx7Var != null) {
                try {
                    jx7Var.close();
                } catch (kx7 e) {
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
                we4 we4Var = ((ug3) this.c.b).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                tjf.d(length, "Invalid file size = %s", z);
                we4Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((o16) this.b.a).a(lt7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nx7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
