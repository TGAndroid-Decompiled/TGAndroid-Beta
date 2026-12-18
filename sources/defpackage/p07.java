package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class p07 extends i07 {
    public static ju3 b0;
    public static ju3 c0;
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
    public o07 Z;
    public ArrayList a0;

    public p07(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final p07 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        p07 p07Var = new p07(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        p07Var.K = this.K;
        p07Var.L = this.L;
        p07Var.M = this.M;
        p07Var.N = this.N;
        p07Var.R = this.R;
        p07Var.S = this.S;
        p07Var.T = this.T;
        p07Var.U = this.U;
        p07Var.O = this.O;
        p07Var.a = this.a;
        p07Var.c = this.c;
        p07Var.h = this.h;
        p07Var.i = this.i;
        p07Var.j = this.j;
        p07Var.k = this.k;
        p07Var.l = this.l;
        p07Var.n = this.n;
        p07Var.o = this.o;
        p07Var.p = this.p;
        p07Var.q = this.q;
        p07Var.r = this.r;
        p07Var.s = this.s;
        p07Var.t = this.t;
        p07Var.u = this.u;
        p07Var.v = this.v;
        p07Var.w = this.w;
        p07Var.m = this.m;
        p07Var.x = this.x;
        p07Var.A = this.A;
        p07Var.g = this.g;
        p07Var.z = this.z;
        p07Var.M = this.M;
        p07Var.N = this.N;
        p07Var.V = this.V;
        p07Var.W = this.W;
        p07Var.m = this.m;
        p07Var.P = this.P;
        return p07Var;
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
            return !hwa.e1;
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
                o07 o07Var = this.Z;
                if (o07Var != null) {
                    b0.cancelRunnable(o07Var);
                    this.Z = null;
                }
                ju3 ju3Var = c0;
                if (ju3Var == null) {
                    ju3Var = new ju3("livePhotoUrgentQueue", true);
                    c0 = ju3Var;
                }
                ju3Var.postRunnable(new o07(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            ju3 ju3Var2 = b0;
            if (ju3Var2 == null) {
                ju3Var2 = new ju3("livePhotoQueue", true);
                b0 = ju3Var2;
            }
            o07 o07Var2 = new o07(this, (byte) 0);
            this.Z = o07Var2;
            ju3Var2.postRunnable(o07Var2);
        }
        return false;
    }

    public final void k() {
        o01 o01Var;
        mk2 mk2Var;
        long currentTimeMillis = System.currentTimeMillis();
        st7 st7Var = null;
        try {
            o01Var = o01.b(new File(this.I));
        } catch (Exception e) {
            pj4.g(e, true);
            o01Var = null;
        }
        if (o01Var != null) {
            long j = o01Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = o01Var.b;
            }
        } else {
            try {
                String b = new ub4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        mk2Var = y3e.a(b);
                    } catch (NumberFormatException | md8 | XmlPullParserException unused) {
                        v0e.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        mk2Var = null;
                    }
                    if (mk2Var != null) {
                        hp9 hp9Var = (hp9) mk2Var.c;
                        st7 st7Var2 = null;
                        for (int i = 0; i < hp9Var.d; i++) {
                            st7 st7Var3 = (st7) hp9Var.get(i);
                            String str = st7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                st7Var = st7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                st7Var2 = st7Var3;
                            }
                        }
                        if (st7Var != null && st7Var2 != null && st7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - st7Var2.c;
                                this.P = mk2Var.b;
                            } catch (Exception e2) {
                                pj4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                pj4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        le9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p07.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public p07(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
