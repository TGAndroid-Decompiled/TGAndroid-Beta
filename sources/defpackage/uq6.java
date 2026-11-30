package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class uq6 extends nq6 {
    public static hp3 b0;
    public static hp3 c0;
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
    public tq6 Z;
    public ArrayList a0;

    public uq6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final uq6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        uq6 uq6Var = new uq6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        uq6Var.K = this.K;
        uq6Var.L = this.L;
        uq6Var.M = this.M;
        uq6Var.N = this.N;
        uq6Var.R = this.R;
        uq6Var.S = this.S;
        uq6Var.T = this.T;
        uq6Var.U = this.U;
        uq6Var.O = this.O;
        uq6Var.a = this.a;
        uq6Var.c = this.c;
        uq6Var.h = this.h;
        uq6Var.i = this.i;
        uq6Var.j = this.j;
        uq6Var.k = this.k;
        uq6Var.l = this.l;
        uq6Var.n = this.n;
        uq6Var.o = this.o;
        uq6Var.p = this.p;
        uq6Var.q = this.q;
        uq6Var.r = this.r;
        uq6Var.s = this.s;
        uq6Var.t = this.t;
        uq6Var.u = this.u;
        uq6Var.v = this.v;
        uq6Var.w = this.w;
        uq6Var.m = this.m;
        uq6Var.x = this.x;
        uq6Var.A = this.A;
        uq6Var.g = this.g;
        uq6Var.z = this.z;
        uq6Var.M = this.M;
        uq6Var.N = this.N;
        uq6Var.V = this.V;
        uq6Var.W = this.W;
        uq6Var.m = this.m;
        uq6Var.P = this.P;
        return uq6Var;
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
            return !qia.e1;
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
                tq6 tq6Var = this.Z;
                if (tq6Var != null) {
                    b0.cancelRunnable(tq6Var);
                    this.Z = null;
                }
                hp3 hp3Var = c0;
                if (hp3Var == null) {
                    hp3Var = new hp3("livePhotoUrgentQueue", true);
                    c0 = hp3Var;
                }
                hp3Var.postRunnable(new tq6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            hp3 hp3Var2 = b0;
            if (hp3Var2 == null) {
                hp3Var2 = new hp3("livePhotoQueue", true);
                b0 = hp3Var2;
            }
            tq6 tq6Var2 = new tq6(this, (byte) 0);
            this.Z = tq6Var2;
            hp3Var2.postRunnable(tq6Var2);
        }
        return false;
    }

    public final void k() {
        sy0 sy0Var;
        ih2 ih2Var;
        long currentTimeMillis = System.currentTimeMillis();
        xj7 xj7Var = null;
        try {
            sy0Var = sy0.b(new File(this.I));
        } catch (Exception e) {
            ed4.g(e, true);
            sy0Var = null;
        }
        if (sy0Var != null) {
            long j = sy0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = sy0Var.b;
            }
        } else {
            try {
                String b = new j64(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ih2Var = bnd.a(b);
                    } catch (NumberFormatException | l18 | XmlPullParserException unused) {
                        xjd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ih2Var = null;
                    }
                    if (ih2Var != null) {
                        yc9 yc9Var = (yc9) ih2Var.c;
                        xj7 xj7Var2 = null;
                        for (int i = 0; i < yc9Var.d; i++) {
                            xj7 xj7Var3 = (xj7) yc9Var.get(i);
                            String str = xj7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                xj7Var = xj7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                xj7Var2 = xj7Var3;
                            }
                        }
                        if (xj7Var != null && xj7Var2 != null && xj7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - xj7Var2.c;
                                this.P = ih2Var.b;
                            } catch (Exception e2) {
                                ed4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ed4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        jl9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uq6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public uq6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
