package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class ct6 extends vs6 {
    public static br3 b0;
    public static br3 c0;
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
    public bt6 Z;
    public ArrayList a0;

    public ct6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final ct6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        ct6 ct6Var = new ct6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        ct6Var.K = this.K;
        ct6Var.L = this.L;
        ct6Var.M = this.M;
        ct6Var.N = this.N;
        ct6Var.R = this.R;
        ct6Var.S = this.S;
        ct6Var.T = this.T;
        ct6Var.U = this.U;
        ct6Var.O = this.O;
        ct6Var.a = this.a;
        ct6Var.c = this.c;
        ct6Var.h = this.h;
        ct6Var.i = this.i;
        ct6Var.j = this.j;
        ct6Var.k = this.k;
        ct6Var.l = this.l;
        ct6Var.n = this.n;
        ct6Var.o = this.o;
        ct6Var.p = this.p;
        ct6Var.q = this.q;
        ct6Var.r = this.r;
        ct6Var.s = this.s;
        ct6Var.t = this.t;
        ct6Var.u = this.u;
        ct6Var.v = this.v;
        ct6Var.w = this.w;
        ct6Var.m = this.m;
        ct6Var.x = this.x;
        ct6Var.A = this.A;
        ct6Var.g = this.g;
        ct6Var.z = this.z;
        ct6Var.M = this.M;
        ct6Var.N = this.N;
        ct6Var.V = this.V;
        ct6Var.W = this.W;
        ct6Var.m = this.m;
        ct6Var.P = this.P;
        return ct6Var;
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
            return !fma.d1;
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
                bt6 bt6Var = this.Z;
                if (bt6Var != null) {
                    b0.cancelRunnable(bt6Var);
                    this.Z = null;
                }
                br3 br3Var = c0;
                if (br3Var == null) {
                    br3Var = new br3("livePhotoUrgentQueue", true);
                    c0 = br3Var;
                }
                br3Var.postRunnable(new bt6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            br3 br3Var2 = b0;
            if (br3Var2 == null) {
                br3Var2 = new br3("livePhotoQueue", true);
                b0 = br3Var2;
            }
            bt6 bt6Var2 = new bt6(this, (byte) 0);
            this.Z = bt6Var2;
            br3Var2.postRunnable(bt6Var2);
        }
        return false;
    }

    public final void k() {
        vz0 vz0Var;
        ti2 ti2Var;
        long currentTimeMillis = System.currentTimeMillis();
        fm7 fm7Var = null;
        try {
            vz0Var = vz0.b(new File(this.I));
        } catch (Exception e) {
            if4.g(e, true);
            vz0Var = null;
        }
        if (vz0Var != null) {
            long j = vz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = vz0Var.b;
            }
        } else {
            try {
                String b = new d84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ti2Var = zqd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | u48 unused) {
                        vnd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ti2Var = null;
                    }
                    if (ti2Var != null) {
                        ig9 ig9Var = (ig9) ti2Var.c;
                        fm7 fm7Var2 = null;
                        for (int i = 0; i < ig9Var.d; i++) {
                            fm7 fm7Var3 = (fm7) ig9Var.get(i);
                            String str = fm7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                fm7Var = fm7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                fm7Var2 = fm7Var3;
                            }
                        }
                        if (fm7Var != null && fm7Var2 != null && fm7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - fm7Var2.c;
                                this.P = ti2Var.b;
                            } catch (Exception e2) {
                                if4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                if4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        to9.s("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ct6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public ct6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
