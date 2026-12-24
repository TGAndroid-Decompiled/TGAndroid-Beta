package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class a27 extends t17 {
    public static qv3 b0;
    public static qv3 c0;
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
    public z17 Z;
    public ArrayList a0;

    public a27(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final a27 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        a27 a27Var = new a27(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        a27Var.K = this.K;
        a27Var.L = this.L;
        a27Var.M = this.M;
        a27Var.N = this.N;
        a27Var.R = this.R;
        a27Var.S = this.S;
        a27Var.T = this.T;
        a27Var.U = this.U;
        a27Var.O = this.O;
        a27Var.a = this.a;
        a27Var.c = this.c;
        a27Var.h = this.h;
        a27Var.i = this.i;
        a27Var.j = this.j;
        a27Var.k = this.k;
        a27Var.l = this.l;
        a27Var.n = this.n;
        a27Var.o = this.o;
        a27Var.p = this.p;
        a27Var.q = this.q;
        a27Var.r = this.r;
        a27Var.s = this.s;
        a27Var.t = this.t;
        a27Var.u = this.u;
        a27Var.v = this.v;
        a27Var.w = this.w;
        a27Var.m = this.m;
        a27Var.x = this.x;
        a27Var.A = this.A;
        a27Var.g = this.g;
        a27Var.z = this.z;
        a27Var.M = this.M;
        a27Var.N = this.N;
        a27Var.V = this.V;
        a27Var.W = this.W;
        a27Var.m = this.m;
        a27Var.P = this.P;
        return a27Var;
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
            return !yxa.e1;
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
                z17 z17Var = this.Z;
                if (z17Var != null) {
                    b0.cancelRunnable(z17Var);
                    this.Z = null;
                }
                qv3 qv3Var = c0;
                if (qv3Var == null) {
                    qv3Var = new qv3("livePhotoUrgentQueue", true);
                    c0 = qv3Var;
                }
                qv3Var.postRunnable(new z17(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            qv3 qv3Var2 = b0;
            if (qv3Var2 == null) {
                qv3Var2 = new qv3("livePhotoQueue", true);
                b0 = qv3Var2;
            }
            z17 z17Var2 = new z17(this, (byte) 0);
            this.Z = z17Var2;
            qv3Var2.postRunnable(z17Var2);
        }
        return false;
    }

    public final void k() {
        o11 o11Var;
        pl2 pl2Var;
        long currentTimeMillis = System.currentTimeMillis();
        ev7 ev7Var = null;
        try {
            o11Var = o11.b(new File(this.I));
        } catch (Exception e) {
            tk4.g(e, true);
            o11Var = null;
        }
        if (o11Var != null) {
            long j = o11Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = o11Var.b;
            }
        } else {
            try {
                String b = new ad4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        pl2Var = n6e.a(b);
                    } catch (bf8 | NumberFormatException | XmlPullParserException unused) {
                        j3e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        pl2Var = null;
                    }
                    if (pl2Var != null) {
                        zq9 zq9Var = (zq9) pl2Var.c;
                        ev7 ev7Var2 = null;
                        for (int i = 0; i < zq9Var.d; i++) {
                            ev7 ev7Var3 = (ev7) zq9Var.get(i);
                            String str = ev7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                ev7Var = ev7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                ev7Var2 = ev7Var3;
                            }
                        }
                        if (ev7Var != null && ev7Var2 != null && ev7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - ev7Var2.c;
                                this.P = pl2Var.b;
                            } catch (Exception e2) {
                                tk4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                tk4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        dg9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a27.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public a27(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
