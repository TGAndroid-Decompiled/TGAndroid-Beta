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
public final class qw7 {
    public static final long t = ovc.X(500);
    public final String a;
    public final ah3 b;
    public final y2a c;
    public final SparseArray d;
    public final ew4 e;
    public boolean f;
    public boolean g;
    public int h;
    public long i;
    public long j;
    public long k;
    public mw7 l;
    public final byte m;
    public boolean n;
    public boolean o;
    public long p;
    public long q;
    public volatile int r;
    public volatile int s;

    public qw7(String str, ah3 ah3Var, y2a y2aVar, int i, ew4 ew4Var) {
        boolean z;
        this.a = str;
        this.b = ah3Var;
        this.c = y2aVar;
        boolean z2 = false;
        if (i != 0 && i != 1) {
            z = false;
        } else {
            z = true;
        }
        nif.f(z);
        this.m = i;
        if ((i == 0 && ew4Var == null) || (i == 1 && ew4Var != null)) {
            z2 = true;
        }
        nif.e("appendVideoFormat must be present if and only if muxerMode is MUXER_MODE_MUX_PARTIAL.", z2);
        this.e = ew4Var;
        this.d = new SparseArray();
        this.h = -2;
        this.p = -9223372036854775807L;
        this.j = Long.MAX_VALUE;
    }

    public static pw7 c(SparseArray sparseArray) {
        if (sparseArray.size() == 0) {
            return null;
        }
        pw7 pw7Var = (pw7) sparseArray.valueAt(0);
        for (int i = 1; i < sparseArray.size(); i++) {
            pw7 pw7Var2 = (pw7) sparseArray.valueAt(i);
            if (pw7Var2.f < pw7Var.f) {
                pw7Var = pw7Var2;
            }
        }
        return pw7Var;
    }

    public final void a(ew4 ew4Var) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int i;
        String str = ew4Var.t;
        int h = ns7.h(str);
        int i2 = 0;
        boolean z5 = false;
        boolean z6 = false;
        if (h != 1 && h != 2) {
            z = false;
        } else {
            z = true;
        }
        nif.h(z, "Unsupported track format: %s", str);
        if (h == 2) {
            dw4 a = ew4Var.a();
            a.F = (ew4Var.G + this.r) % 360;
            ew4Var = new ew4(a);
            if (this.m == 1) {
                ew4 ew4Var2 = this.e;
                ew4Var2.getClass();
                boolean c = ew4Var.c(ew4Var2);
                List list = ew4Var.w;
                List list2 = ew4Var2.w;
                if (!c) {
                    if (Objects.equals(ew4Var2.t, "video/avc") && Objects.equals(ew4Var.t, "video/avc") && list2.size() == 2 && list.size() == 2 && Arrays.equals((byte[]) list2.get(1), (byte[]) list.get(1))) {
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
                                        byte[] bArr3 = h1e.c;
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
                    dw4 a2 = ew4Var.a();
                    a2.v = list;
                    ew4Var = new ew4(a2);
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
                nif.q(z5);
                ew4 ew4Var3 = ((pw7) this.d.get(2)).a;
                if (Objects.equals(ew4Var3.t, ew4Var.t)) {
                    if (ew4Var3.A == ew4Var.A) {
                        if (ew4Var3.B == ew4Var.B) {
                            if (ew4Var3.G == ew4Var.G) {
                                ew4 ew4Var4 = this.e;
                                ew4Var4.getClass();
                                if (!ew4Var.c(ew4Var4)) {
                                    throw new Exception("The initialization data of the newly added track format doesn't match appendVideoFormat.");
                                }
                                return;
                            }
                            throw new Exception("Video format mismatch - rotationDegrees: " + ew4Var3.G + " != " + ew4Var.G);
                        }
                        throw new Exception("Video format mismatch - height: " + ew4Var3.B + " != " + ew4Var.B);
                    }
                    throw new Exception("Video format mismatch - width: " + ew4Var3.A + " != " + ew4Var.A);
                }
                throw new Exception("Video format mismatch - sampleMimeType: " + ew4Var3.t + " != " + ew4Var.t);
            } else if (h == 1) {
                if (this.d.indexOfKey(1) >= 0) {
                    z6 = true;
                }
                nif.q(z6);
                ew4 ew4Var5 = ((pw7) this.d.get(1)).a;
                if (Objects.equals(ew4Var5.t, ew4Var.t)) {
                    if (ew4Var5.N == ew4Var.N) {
                        if (ew4Var5.P == ew4Var.P) {
                            if (!ew4Var5.c(ew4Var)) {
                                throw new Exception("Audio format mismatch - initializationData.");
                            }
                            return;
                        }
                        throw new Exception("Audio format mismatch - sampleRate: " + ew4Var5.P + " != " + ew4Var.P);
                    }
                    throw new Exception("Audio format mismatch - channelCount: " + ew4Var5.N + " != " + ew4Var.N);
                }
                throw new Exception("Audio format mismatch - sampleMimeType: " + ew4Var5.t + " != " + ew4Var.t);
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
        nif.p("The track count should be set before the formats are added.", z2);
        if (this.d.size() < i5) {
            z3 = true;
        } else {
            z3 = false;
        }
        nif.p("All track formats have already been added.", z3);
        if (this.d.indexOfKey(h) >= 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        nif.o(h, "There is already a track of type %s", !z4);
        mw7 mw7Var = this.l;
        if (mw7Var == null) {
            ah3 ah3Var = this.b;
            String str2 = this.a;
            Object obj = ah3Var.a;
            try {
                bh3 bh3Var = new bh3(new m06(new hu7(new rj4(new FileOutputStream(str2)))));
                this.l = bh3Var;
                mw7Var = bh3Var;
            } catch (FileNotFoundException e) {
                throw new Exception("Error creating file output stream", e);
            }
        }
        pw7 pw7Var = new pw7(mw7Var.j(ew4Var), ew4Var);
        if (h == 1 && (i = ew4Var.R) > 0) {
            this.q = ovc.g0(i, 1000000L, ew4Var.P, RoundingMode.FLOOR);
        }
        this.d.put(h, pw7Var);
        ovc.M(h);
        LinkedHashMap linkedHashMap = nd3.a;
        synchronized (nd3.class) {
        }
        if (ew4Var.m != null) {
            while (true) {
                cs7[] cs7VarArr = ew4Var.m.a;
                if (i2 >= cs7VarArr.length) {
                    break;
                }
                this.l.f(cs7VarArr[i2]);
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
            mw7 mw7Var = this.l;
            if (mw7Var != null) {
                try {
                    mw7Var.close();
                } catch (nw7 e) {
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
                ud4 ud4Var = ((sf3) this.c.b).o;
                if (length <= 0 && length != -1) {
                    z = false;
                }
                nif.d(length, "Invalid file size = %s", z);
                ud4Var.c = length;
            }
        }
    }

    public final boolean d(String str) {
        return ((l06) this.b.a).a(ns7.h(str)).contains(str);
    }

    public final boolean e(int r11, java.nio.ByteBuffer r12, boolean r13, long r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qw7.e(int, java.nio.ByteBuffer, boolean, long):boolean");
    }
}
