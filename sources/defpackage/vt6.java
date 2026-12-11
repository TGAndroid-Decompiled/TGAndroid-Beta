package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class vt6 extends ot6 {
    public static dr3 b0;
    public static dr3 c0;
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
    public ut6 Z;
    public ArrayList a0;

    public vt6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final vt6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        vt6 vt6Var = new vt6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        vt6Var.K = this.K;
        vt6Var.L = this.L;
        vt6Var.M = this.M;
        vt6Var.N = this.N;
        vt6Var.R = this.R;
        vt6Var.S = this.S;
        vt6Var.T = this.T;
        vt6Var.U = this.U;
        vt6Var.O = this.O;
        vt6Var.a = this.a;
        vt6Var.c = this.c;
        vt6Var.h = this.h;
        vt6Var.i = this.i;
        vt6Var.j = this.j;
        vt6Var.k = this.k;
        vt6Var.l = this.l;
        vt6Var.n = this.n;
        vt6Var.o = this.o;
        vt6Var.p = this.p;
        vt6Var.q = this.q;
        vt6Var.r = this.r;
        vt6Var.s = this.s;
        vt6Var.t = this.t;
        vt6Var.u = this.u;
        vt6Var.v = this.v;
        vt6Var.w = this.w;
        vt6Var.m = this.m;
        vt6Var.x = this.x;
        vt6Var.A = this.A;
        vt6Var.g = this.g;
        vt6Var.z = this.z;
        vt6Var.M = this.M;
        vt6Var.N = this.N;
        vt6Var.V = this.V;
        vt6Var.W = this.W;
        vt6Var.m = this.m;
        vt6Var.P = this.P;
        return vt6Var;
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
            return !uma.d1;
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
                ut6 ut6Var = this.Z;
                if (ut6Var != null) {
                    b0.cancelRunnable(ut6Var);
                    this.Z = null;
                }
                dr3 dr3Var = c0;
                if (dr3Var == null) {
                    dr3Var = new dr3("livePhotoUrgentQueue", true);
                    c0 = dr3Var;
                }
                dr3Var.postRunnable(new ut6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            dr3 dr3Var2 = b0;
            if (dr3Var2 == null) {
                dr3Var2 = new dr3("livePhotoQueue", true);
                b0 = dr3Var2;
            }
            ut6 ut6Var2 = new ut6(this, (byte) 0);
            this.Z = ut6Var2;
            dr3Var2.postRunnable(ut6Var2);
        }
        return false;
    }

    public final void k() {
        a01 a01Var;
        xi2 xi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        ym7 ym7Var = null;
        try {
            a01Var = a01.b(new File(this.I));
        } catch (Exception e) {
            lf4.g(e, true);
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
                String b = new g84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        xi2Var = mrd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | r58 unused) {
                        hod.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        xi2Var = null;
                    }
                    if (xi2Var != null) {
                        dh9 dh9Var = (dh9) xi2Var.c;
                        ym7 ym7Var2 = null;
                        for (int i = 0; i < dh9Var.d; i++) {
                            ym7 ym7Var3 = (ym7) dh9Var.get(i);
                            String str = ym7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                ym7Var = ym7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                ym7Var2 = ym7Var3;
                            }
                        }
                        if (ym7Var != null && ym7Var2 != null && ym7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - ym7Var2.c;
                                this.P = xi2Var.b;
                            } catch (Exception e2) {
                                lf4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                lf4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        gp9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vt6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public vt6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
