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
public final class tq7 {
    public static final long t = t7f.X(500);
    public final String a;
    public final bf3 b;
    public final yu9 c;
    public final SparseArray d;
    public final dt4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public pq7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public tq7(String str, bf3 bf3Var, yu9 yu9Var, int i, dt4 dt4Var) {
        boolean z;
        this.a = str;
        this.b = bf3Var;
        this.c = yu9Var;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        evh.f(z);
        this.m = i;
        if ((i == 0 && dt4Var == null) || (i == 1 && dt4Var != null)) {
            z2 = true;
        }
        evh.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = dt4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static sq7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        sq7 sq7Var = (sq7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            sq7 sq7Var2 = (sq7) sparseArray.valueAt(i);
            if (sq7Var2.f < sq7Var.f) {
                sq7Var = sq7Var2;
            }
        }
        return sq7Var;
    }

    public final void a(dt4 dt4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = dt4Var.t;
        int h = sm7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        evh.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            ct4 a = dt4Var.a();
            a.F = (dt4Var.G + this.r) % 360;
            dt4Var = new dt4(a);
            if (this.m == 1) {
                dt4 dt4Var2 = this.e;
                dt4Var2.getClass();
                boolean c = dt4Var.c(dt4Var2);
                List list = dt4Var.w;
                List list2 = dt4Var2.w;
                if (!c) {
                    if (Objects.equals(dt4Var2.t, "video/avc") && Objects.equals(dt4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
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
                                        byte[] bArr3 = aeg.a;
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
                    ct4 a2 = dt4Var.a();
                    a2.v = list;
                    dt4Var = new dt4(a2);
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
                evh.q(z5);
                dt4 dt4Var3 = ((sq7) this.d.get(2)).a;
                if (Objects.equals(dt4Var3.t, dt4Var.t)) {
                    if (dt4Var3.A == dt4Var.A) {
                        if (dt4Var3.B == dt4Var.B) {
                            if (dt4Var3.G == dt4Var.G) {
                                dt4 dt4Var4 = this.e;
                                dt4Var4.getClass();
                                if (!dt4Var.c(dt4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + dt4Var3.G + " != " + dt4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + dt4Var3.B + " != " + dt4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + dt4Var3.A + " != " + dt4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + dt4Var3.t + " != " + dt4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                evh.q(z6);
                dt4 dt4Var5 = ((sq7) this.d.get(1)).a;
                if (Objects.equals(dt4Var5.t, dt4Var.t)) {
                    if (dt4Var5.N == dt4Var.N) {
                        if (dt4Var5.P == dt4Var.P) {
                            if (!dt4Var5.c(dt4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + dt4Var5.P + " != " + dt4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + dt4Var5.N + " != " + dt4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + dt4Var5.t + " != " + dt4Var.t);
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
        evh.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        evh.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        evh.o(h, "There is already a track of type %s", !z4);
        pq7 pq7Var = this.l;
        if (pq7Var == null) {
            bf3 bf3Var = this.b;
            String str2 = this.a;
            Object obj = bf3Var.b;
            try {
                cf3 cf3Var = new cf3(new vv5(new mo7(new vg4(new FileOutputStream(str2)))));
                this.l = cf3Var;
                pq7Var = cf3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        sq7 sq7Var = new sq7(pq7Var.k(dt4Var), dt4Var);
        if (h == 1 && (i = dt4Var.R) > 0) {
            this.q = t7f.g0(i, 1000000L, dt4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, sq7Var);
        t7f.M(h);
        LinkedHashMap linkedHashMap = mb3.a;
        synchronized (mb3.class) {
        }
        if (dt4Var.m != null) {
            while (true) {
                hm7[] hm7VarArr = dt4Var.m.a;
                if (i2 >= hm7VarArr.length) {
                    break;
                }
                this.l.g(hm7VarArr[i2]);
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
            pq7 pq7Var = this.l;
            if (pq7Var != null) {
                try {
                    pq7Var.close();
                } catch (qq7 e) {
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
                cb4 cb4Var = ((rd3) this.c.b).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                evh.d(length, "Invalid file size = %s", z);
                cb4Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((uv5) this.b.b).a(sm7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tq7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
