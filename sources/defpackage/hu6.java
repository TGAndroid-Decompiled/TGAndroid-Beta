package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class hu6 extends au6 {
    public static er3 b0;
    public static er3 c0;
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
    public gu6 Z;
    public ArrayList a0;

    public hu6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final hu6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        hu6 hu6Var = new hu6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        hu6Var.K = this.K;
        hu6Var.L = this.L;
        hu6Var.M = this.M;
        hu6Var.N = this.N;
        hu6Var.R = this.R;
        hu6Var.S = this.S;
        hu6Var.T = this.T;
        hu6Var.U = this.U;
        hu6Var.O = this.O;
        hu6Var.a = this.a;
        hu6Var.c = this.c;
        hu6Var.h = this.h;
        hu6Var.i = this.i;
        hu6Var.j = this.j;
        hu6Var.k = this.k;
        hu6Var.l = this.l;
        hu6Var.n = this.n;
        hu6Var.o = this.o;
        hu6Var.p = this.p;
        hu6Var.q = this.q;
        hu6Var.r = this.r;
        hu6Var.s = this.s;
        hu6Var.t = this.t;
        hu6Var.u = this.u;
        hu6Var.v = this.v;
        hu6Var.w = this.w;
        hu6Var.m = this.m;
        hu6Var.x = this.x;
        hu6Var.A = this.A;
        hu6Var.g = this.g;
        hu6Var.z = this.z;
        hu6Var.M = this.M;
        hu6Var.N = this.N;
        hu6Var.V = this.V;
        hu6Var.W = this.W;
        hu6Var.m = this.m;
        hu6Var.P = this.P;
        return hu6Var;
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
            return !bna.d1;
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
                gu6 gu6Var = this.Z;
                if (gu6Var != null) {
                    b0.cancelRunnable(gu6Var);
                    this.Z = null;
                }
                er3 er3Var = c0;
                if (er3Var == null) {
                    er3Var = new er3("livePhotoUrgentQueue", true);
                    c0 = er3Var;
                }
                er3Var.postRunnable(new gu6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            er3 er3Var2 = b0;
            if (er3Var2 == null) {
                er3Var2 = new er3("livePhotoQueue", true);
                b0 = er3Var2;
            }
            gu6 gu6Var2 = new gu6(this, (byte) 0);
            this.Z = gu6Var2;
            er3Var2.postRunnable(gu6Var2);
        }
        return false;
    }

    public final void k() {
        a01 a01Var;
        xi2 xi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        ln7 ln7Var = null;
        try {
            a01Var = a01.b(new File(this.I));
        } catch (Exception e) {
            mf4.g(e, true);
            a01Var = null;
        }
        if (a01Var != null) {
            long j = a01Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = a01Var.b;
            }
        } else {
            try {
                String b = new h84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        xi2Var = srd.a(b);
                    } catch (c68 | NumberFormatException | XmlPullParserException unused) {
                        ood.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        xi2Var = null;
                    }
                    if (xi2Var != null) {
                        mh9 mh9Var = (mh9) xi2Var.c;
                        ln7 ln7Var2 = null;
                        for (int i = 0; i < mh9Var.d; i++) {
                            ln7 ln7Var3 = (ln7) mh9Var.get(i);
                            String str = ln7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                ln7Var = ln7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                ln7Var2 = ln7Var3;
                            }
                        }
                        if (ln7Var != null && ln7Var2 != null && ln7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - ln7Var2.c;
                                this.P = xi2Var.b;
                            } catch (Exception e2) {
                                mf4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                mf4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        op9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hu6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public hu6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
