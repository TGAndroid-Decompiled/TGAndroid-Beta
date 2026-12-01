package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class rr6 extends kr6 {
    public static aq3 b0;
    public static aq3 c0;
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
    public qr6 Z;
    public ArrayList a0;

    public rr6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final rr6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        rr6 rr6Var = new rr6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        rr6Var.K = this.K;
        rr6Var.L = this.L;
        rr6Var.M = this.M;
        rr6Var.N = this.N;
        rr6Var.R = this.R;
        rr6Var.S = this.S;
        rr6Var.T = this.T;
        rr6Var.U = this.U;
        rr6Var.O = this.O;
        rr6Var.a = this.a;
        rr6Var.c = this.c;
        rr6Var.h = this.h;
        rr6Var.i = this.i;
        rr6Var.j = this.j;
        rr6Var.k = this.k;
        rr6Var.l = this.l;
        rr6Var.n = this.n;
        rr6Var.o = this.o;
        rr6Var.p = this.p;
        rr6Var.q = this.q;
        rr6Var.r = this.r;
        rr6Var.s = this.s;
        rr6Var.t = this.t;
        rr6Var.u = this.u;
        rr6Var.v = this.v;
        rr6Var.w = this.w;
        rr6Var.m = this.m;
        rr6Var.x = this.x;
        rr6Var.A = this.A;
        rr6Var.g = this.g;
        rr6Var.z = this.z;
        rr6Var.M = this.M;
        rr6Var.N = this.N;
        rr6Var.V = this.V;
        rr6Var.W = this.W;
        rr6Var.m = this.m;
        rr6Var.P = this.P;
        return rr6Var;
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
            return !sja.e1;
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
                qr6 qr6Var = this.Z;
                if (qr6Var != null) {
                    b0.cancelRunnable(qr6Var);
                    this.Z = null;
                }
                aq3 aq3Var = c0;
                if (aq3Var == null) {
                    aq3Var = new aq3("livePhotoUrgentQueue", true);
                    c0 = aq3Var;
                }
                aq3Var.postRunnable(new qr6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            aq3 aq3Var2 = b0;
            if (aq3Var2 == null) {
                aq3Var2 = new aq3("livePhotoQueue", true);
                b0 = aq3Var2;
            }
            qr6 qr6Var2 = new qr6(this, (byte) 0);
            this.Z = qr6Var2;
            aq3Var2.postRunnable(qr6Var2);
        }
        return false;
    }

    public final void k() {
        dz0 dz0Var;
        bi2 bi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        xk7 xk7Var = null;
        try {
            dz0Var = dz0.b(new File(this.I));
        } catch (Exception e) {
            zd4.g(e, true);
            dz0Var = null;
        }
        if (dz0Var != null) {
            long j = dz0Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = dz0Var.b;
            }
        } else {
            try {
                String b = new e74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        bi2Var = cod.a(b);
                    } catch (NumberFormatException | m28 | XmlPullParserException unused) {
                        xkd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        bi2Var = null;
                    }
                    if (bi2Var != null) {
                        zd9 zd9Var = (zd9) bi2Var.c;
                        xk7 xk7Var2 = null;
                        for (int i = 0; i < zd9Var.d; i++) {
                            xk7 xk7Var3 = (xk7) zd9Var.get(i);
                            String str = xk7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                xk7Var = xk7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                xk7Var2 = xk7Var3;
                            }
                        }
                        if (xk7Var != null && xk7Var2 != null && xk7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - xk7Var2.c;
                                this.P = bi2Var.b;
                            } catch (Exception e2) {
                                zd4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                zd4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        jm9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public rr6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
