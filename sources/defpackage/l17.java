package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class l17 extends e17 {
    public static ov3 b0;
    public static ov3 c0;
    public int B;
    public final int C;
    public long D;
    public int E;
    public int F;
    public int G;
    public long H;
    public String I;
    public int J;
    public int K;
    public boolean L;
    public boolean M;
    public long N;
    public Boolean O;
    public long P;
    public int Q;
    public boolean R;
    public TLRPC.VideoSize S;
    public int T;
    public int U;
    public volatile boolean V;
    public boolean W;
    public boolean X;
    public boolean Y;
    public k17 Z;
    public ArrayList a0;

    public l17(int i, String str, int i2, boolean z, int i3, int i4) {
        this.Q = -1;
        this.B = 0;
        this.C = i;
        this.D = 0L;
        this.I = str;
        this.F = i3;
        this.G = i4;
        this.H = 0L;
        if (z) {
            this.E = i2;
        } else {
            this.J = i2;
        }
        this.b = z;
    }

    @Override
    public final String a() {
        return this.I;
    }

    @Override
    public final boolean d() {
        if (this.V) {
            return this.W;
        }
        synchronized (this) {
            if (!this.V) {
                if (!this.b) {
                    k();
                }
                this.V = true;
            }
        }
        return this.W;
    }

    @Override
    public final void e() {
        if (this.b && this.i != null) {
            new File(this.i).delete();
            this.i = null;
        }
        this.M = false;
        this.N = 0L;
        super.e();
    }

    public final l17 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        l17 l17Var = new l17(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        l17Var.K = this.K;
        l17Var.L = this.L;
        l17Var.M = this.M;
        l17Var.N = this.N;
        l17Var.R = this.R;
        l17Var.S = this.S;
        l17Var.T = this.T;
        l17Var.U = this.U;
        l17Var.O = this.O;
        l17Var.a = this.a;
        l17Var.c = this.c;
        l17Var.h = this.h;
        l17Var.i = this.i;
        l17Var.j = this.j;
        l17Var.k = this.k;
        l17Var.l = this.l;
        l17Var.n = this.n;
        l17Var.o = this.o;
        l17Var.p = this.p;
        l17Var.q = this.q;
        l17Var.r = this.r;
        l17Var.s = this.s;
        l17Var.t = this.t;
        l17Var.u = this.u;
        l17Var.v = this.v;
        l17Var.w = this.w;
        l17Var.m = this.m;
        l17Var.x = this.x;
        l17Var.A = this.A;
        l17Var.g = this.g;
        l17Var.z = this.z;
        l17Var.M = this.M;
        l17Var.N = this.N;
        l17Var.V = this.V;
        l17Var.W = this.W;
        l17Var.m = this.m;
        l17Var.P = this.P;
        return l17Var;
    }

    public final void g() {
        if (this.I != null) {
            try {
                new File(this.I).delete();
            } catch (Exception unused) {
            }
        }
        if (this.l != null) {
            try {
                new File(this.l).delete();
            } catch (Exception unused2) {
            }
        }
        if (this.j != null) {
            try {
                new File(this.j).delete();
            } catch (Exception unused3) {
            }
        }
        if (this.h != null) {
            try {
                new File(this.h).delete();
            } catch (Exception unused4) {
            }
        }
        if (this.i != null) {
            try {
                new File(this.i).delete();
            } catch (Exception unused5) {
            }
        }
        if (this.k != null) {
            try {
                new File(this.k).delete();
            } catch (Exception unused6) {
            }
        }
    }

    public final boolean h() {
        if (!this.V) {
            if (!this.b || this.X) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean i() {
        Boolean bool = this.O;
        if (bool == null) {
            return !xwa.e1;
        }
        return bool.booleanValue();
    }

    public final boolean j(Runnable runnable, boolean z) {
        if (h()) {
            return true;
        }
        if (runnable != null) {
            ArrayList arrayList = this.a0;
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.a0 = arrayList;
            }
            if (!arrayList.contains(runnable)) {
                this.a0.add(runnable);
            }
        }
        if (z) {
            if (!this.Y) {
                this.Y = true;
                this.X = true;
                k17 k17Var = this.Z;
                if (k17Var != null) {
                    b0.cancelRunnable(k17Var);
                    this.Z = null;
                }
                ov3 ov3Var = c0;
                if (ov3Var == null) {
                    ov3Var = new ov3("livePhotoUrgentQueue", true);
                    c0 = ov3Var;
                }
                ov3Var.postRunnable(new k17(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            ov3 ov3Var2 = b0;
            if (ov3Var2 == null) {
                ov3Var2 = new ov3("livePhotoQueue", true);
                b0 = ov3Var2;
            }
            k17 k17Var2 = new k17(this, (byte) 0);
            this.Z = k17Var2;
            ov3Var2.postRunnable(k17Var2);
        }
        return false;
    }

    public final void k() {
        n11 n11Var;
        nl2 nl2Var;
        long currentTimeMillis = System.currentTimeMillis();
        qu7 qu7Var = null;
        try {
            n11Var = n11.b(new File(this.I));
        } catch (Exception e) {
            rk4.g(e, true);
            n11Var = null;
        }
        if (n11Var != null) {
            long j = n11Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = n11Var.b;
            }
        } else {
            try {
                String b = new yc4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        nl2Var = i5e.a(b);
                    } catch (be8 | NumberFormatException | XmlPullParserException unused) {
                        b2e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        nl2Var = null;
                    }
                    if (nl2Var != null) {
                        zp9 zp9Var = (zp9) nl2Var.c;
                        qu7 qu7Var2 = null;
                        for (int i = 0; i < zp9Var.d; i++) {
                            qu7 qu7Var3 = (qu7) zp9Var.get(i);
                            String str = qu7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                qu7Var = qu7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                qu7Var2 = qu7Var3;
                            }
                        }
                        if (qu7Var != null && qu7Var2 != null && qu7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - qu7Var2.c;
                                this.P = nl2Var.b;
                            } catch (Exception e2) {
                                rk4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                rk4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        hd9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l17.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public l17(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
        this.Q = -1;
        this.B = i;
        this.C = i2;
        this.D = j;
        this.I = str;
        this.F = i5;
        this.G = i6;
        this.H = j2;
        this.E = i4;
        this.J = i3;
        this.b = z;
    }
}
