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
public final class by7 {
    public static final long t = ayc.X(500);
    public final String a;
    public final ei3 b;
    public final n4a c;
    public final SparseArray d;
    public final ix4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public xx7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public by7(String str, ei3 ei3Var, n4a n4aVar, int i, ix4 ix4Var) {
        boolean z;
        this.a = str;
        this.b = ei3Var;
        this.c = n4aVar;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        alf.f(z);
        this.m = i;
        if ((i == 0 && ix4Var == null) || (i == 1 && ix4Var != null)) {
            z2 = true;
        }
        alf.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = ix4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static ay7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        ay7 ay7Var = (ay7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            ay7 ay7Var2 = (ay7) sparseArray.valueAt(i);
            if (ay7Var2.f < ay7Var.f) {
                ay7Var = ay7Var2;
            }
        }
        return ay7Var;
    }

    public final void a(ix4 ix4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = ix4Var.t;
        int h = zt7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        alf.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            hx4 a = ix4Var.a();
            a.F = (ix4Var.G + this.r) % 360;
            ix4Var = new ix4(a);
            if (this.m == 1) {
                ix4 ix4Var2 = this.e;
                ix4Var2.getClass();
                boolean c = ix4Var.c(ix4Var2);
                List list = ix4Var.w;
                List list2 = ix4Var2.w;
                if (!c) {
                    if (Objects.equals(ix4Var2.t, "video/avc") && Objects.equals(ix4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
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
                                        byte[] bArr3 = v3e.c;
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
                    hx4 a2 = ix4Var.a();
                    a2.v = list;
                    ix4Var = new ix4(a2);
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
                alf.q(z5);
                ix4 ix4Var3 = ((ay7) this.d.get(2)).a;
                if (Objects.equals(ix4Var3.t, ix4Var.t)) {
                    if (ix4Var3.A == ix4Var.A) {
                        if (ix4Var3.B == ix4Var.B) {
                            if (ix4Var3.G == ix4Var.G) {
                                ix4 ix4Var4 = this.e;
                                ix4Var4.getClass();
                                if (!ix4Var.c(ix4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + ix4Var3.G + " != " + ix4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + ix4Var3.B + " != " + ix4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + ix4Var3.A + " != " + ix4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + ix4Var3.t + " != " + ix4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                alf.q(z6);
                ix4 ix4Var5 = ((ay7) this.d.get(1)).a;
                if (Objects.equals(ix4Var5.t, ix4Var.t)) {
                    if (ix4Var5.N == ix4Var.N) {
                        if (ix4Var5.P == ix4Var.P) {
                            if (!ix4Var5.c(ix4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + ix4Var5.P + " != " + ix4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + ix4Var5.N + " != " + ix4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + ix4Var5.t + " != " + ix4Var.t);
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
        alf.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        alf.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        alf.o(h, "There is already a track of type %s", !z4);
        xx7 xx7Var = this.l;
        if (xx7Var == null) {
            ei3 ei3Var = this.b;
            String str2 = this.a;
            Object obj = ei3Var.a;
            try {
                fi3 fi3Var = new fi3(new t16(new tv7(new vk4(new FileOutputStream(str2)))));
                this.l = fi3Var;
                xx7Var = fi3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        ay7 ay7Var = new ay7(xx7Var.k(ix4Var), ix4Var);
        if (h == 1 && (i = ix4Var.R) > 0) {
            this.q = ayc.g0(i, 1000000L, ix4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, ay7Var);
        ayc.M(h);
        LinkedHashMap linkedHashMap = re3.a;
        synchronized (re3.class) {
        }
        if (ix4Var.m != null) {
            while (true) {
                ot7[] ot7VarArr = ix4Var.m.a;
                if (i2 >= ot7VarArr.length) {
                    break;
                }
                this.l.g(ot7VarArr[i2]);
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
            xx7 xx7Var = this.l;
            if (xx7Var != null) {
                try {
                    xx7Var.close();
                } catch (yx7 e) {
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
                ye4 ye4Var = ((wg3) this.c.b).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                alf.d(length, "Invalid file size = %s", z);
                ye4Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((s16) this.b.a).a(zt7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.by7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
