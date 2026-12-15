package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class qu6 extends ju6 {
    public static rr3 b0;
    public static rr3 c0;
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
    public pu6 Z;
    public ArrayList a0;

    public qu6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final qu6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        qu6 qu6Var = new qu6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        qu6Var.K = this.K;
        qu6Var.L = this.L;
        qu6Var.M = this.M;
        qu6Var.N = this.N;
        qu6Var.R = this.R;
        qu6Var.S = this.S;
        qu6Var.T = this.T;
        qu6Var.U = this.U;
        qu6Var.O = this.O;
        qu6Var.a = this.a;
        qu6Var.c = this.c;
        qu6Var.h = this.h;
        qu6Var.i = this.i;
        qu6Var.j = this.j;
        qu6Var.k = this.k;
        qu6Var.l = this.l;
        qu6Var.n = this.n;
        qu6Var.o = this.o;
        qu6Var.p = this.p;
        qu6Var.q = this.q;
        qu6Var.r = this.r;
        qu6Var.s = this.s;
        qu6Var.t = this.t;
        qu6Var.u = this.u;
        qu6Var.v = this.v;
        qu6Var.w = this.w;
        qu6Var.m = this.m;
        qu6Var.x = this.x;
        qu6Var.A = this.A;
        qu6Var.g = this.g;
        qu6Var.z = this.z;
        qu6Var.M = this.M;
        qu6Var.N = this.N;
        qu6Var.V = this.V;
        qu6Var.W = this.W;
        qu6Var.m = this.m;
        qu6Var.P = this.P;
        return qu6Var;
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
            return !doa.e1;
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
                pu6 pu6Var = this.Z;
                if (pu6Var != null) {
                    b0.cancelRunnable(pu6Var);
                    this.Z = null;
                }
                rr3 rr3Var = c0;
                if (rr3Var == null) {
                    rr3Var = new rr3("livePhotoUrgentQueue", true);
                    c0 = rr3Var;
                }
                rr3Var.postRunnable(new pu6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            rr3 rr3Var2 = b0;
            if (rr3Var2 == null) {
                rr3Var2 = new rr3("livePhotoQueue", true);
                b0 = rr3Var2;
            }
            pu6 pu6Var2 = new pu6(this, (byte) 0);
            this.Z = pu6Var2;
            rr3Var2.postRunnable(pu6Var2);
        }
        return false;
    }

    public final void k() {
        a01 a01Var;
        jj2 jj2Var;
        long currentTimeMillis = System.currentTimeMillis();
        vn7 vn7Var = null;
        try {
            a01Var = a01.b(new File(this.I));
        } catch (Exception e) {
            zf4.g(e, true);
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
                String b = new u84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        jj2Var = dtd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | s68 unused) {
                        zpd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null) {
                        fi9 fi9Var = (fi9) jj2Var.c;
                        vn7 vn7Var2 = null;
                        for (int i = 0; i < fi9Var.d; i++) {
                            vn7 vn7Var3 = (vn7) fi9Var.get(i);
                            String str = vn7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                vn7Var = vn7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                vn7Var2 = vn7Var3;
                            }
                        }
                        if (vn7Var != null && vn7Var2 != null && vn7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - vn7Var2.c;
                                this.P = jj2Var.b;
                            } catch (Exception e2) {
                                zf4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                zf4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        ms9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qu6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public qu6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
