package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class ls6 extends es6 {
    public static vq3 b0;
    public static vq3 c0;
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
    public ks6 Z;
    public ArrayList a0;

    public ls6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final ls6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ls6 ls6Var = new ls6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ls6Var.K = this.K;
        ls6Var.L = this.L;
        ls6Var.M = this.M;
        ls6Var.N = this.N;
        ls6Var.R = this.R;
        ls6Var.S = this.S;
        ls6Var.T = this.T;
        ls6Var.U = this.U;
        ls6Var.O = this.O;
        ls6Var.a = this.a;
        ls6Var.c = this.c;
        ls6Var.h = this.h;
        ls6Var.i = this.i;
        ls6Var.j = this.j;
        ls6Var.k = this.k;
        ls6Var.l = this.l;
        ls6Var.n = this.n;
        ls6Var.o = this.o;
        ls6Var.p = this.p;
        ls6Var.q = this.q;
        ls6Var.r = this.r;
        ls6Var.s = this.s;
        ls6Var.t = this.t;
        ls6Var.u = this.u;
        ls6Var.v = this.v;
        ls6Var.w = this.w;
        ls6Var.m = this.m;
        ls6Var.x = this.x;
        ls6Var.A = this.A;
        ls6Var.g = this.g;
        ls6Var.z = this.z;
        ls6Var.M = this.M;
        ls6Var.N = this.N;
        ls6Var.V = this.V;
        ls6Var.W = this.W;
        ls6Var.m = this.m;
        ls6Var.P = this.P;
        return ls6Var;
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
            return !mka.d1;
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
                ks6 ks6Var = this.Z;
                if (ks6Var != null) {
                    b0.cancelRunnable(ks6Var);
                    this.Z = null;
                }
                vq3 vq3Var = c0;
                if (vq3Var == null) {
                    vq3Var = new vq3("livePhotoUrgentQueue", true);
                    c0 = vq3Var;
                }
                vq3Var.postRunnable(new ks6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            vq3 vq3Var2 = b0;
            if (vq3Var2 == null) {
                vq3Var2 = new vq3("livePhotoQueue", true);
                b0 = vq3Var2;
            }
            ks6 ks6Var2 = new ks6(this, (byte) 0);
            this.Z = ks6Var2;
            vq3Var2.postRunnable(ks6Var2);
        }
        return false;
    }

    public final void k() {
        pz0 pz0Var;
        oi2 oi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        ol7 ol7Var = null;
        try {
            pz0Var = pz0.b(new File(this.I));
        } catch (Exception e) {
            ve4.g(e, true);
            pz0Var = null;
        }
        if (pz0Var != null) {
            long j = pz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = pz0Var.b;
            }
        } else {
            try {
                String b = new z74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        oi2Var = gpd.a(b);
                    } catch (g38 | NumberFormatException | XmlPullParserException unused) {
                        bmd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        oi2Var = null;
                    }
                    if (oi2Var != null) {
                        te9 te9Var = (te9) oi2Var.c;
                        ol7 ol7Var2 = null;
                        for (int i = 0; i < te9Var.d; i++) {
                            ol7 ol7Var3 = (ol7) te9Var.get(i);
                            String str = ol7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                ol7Var = ol7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                ol7Var2 = ol7Var3;
                            }
                        }
                        if (ol7Var != null && ol7Var2 != null && ol7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - ol7Var2.c;
                                this.P = oi2Var.b;
                            } catch (Exception e2) {
                                ve4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ve4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        dn9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ls6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public ls6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
