package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class sr6 extends lr6 {
    public static bq3 b0;
    public static bq3 c0;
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
    public rr6 Z;
    public ArrayList a0;

    public sr6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final sr6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        sr6 sr6Var = new sr6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        sr6Var.K = this.K;
        sr6Var.L = this.L;
        sr6Var.M = this.M;
        sr6Var.N = this.N;
        sr6Var.R = this.R;
        sr6Var.S = this.S;
        sr6Var.T = this.T;
        sr6Var.U = this.U;
        sr6Var.O = this.O;
        sr6Var.a = this.a;
        sr6Var.c = this.c;
        sr6Var.h = this.h;
        sr6Var.i = this.i;
        sr6Var.j = this.j;
        sr6Var.k = this.k;
        sr6Var.l = this.l;
        sr6Var.n = this.n;
        sr6Var.o = this.o;
        sr6Var.p = this.p;
        sr6Var.q = this.q;
        sr6Var.r = this.r;
        sr6Var.s = this.s;
        sr6Var.t = this.t;
        sr6Var.u = this.u;
        sr6Var.v = this.v;
        sr6Var.w = this.w;
        sr6Var.m = this.m;
        sr6Var.x = this.x;
        sr6Var.A = this.A;
        sr6Var.g = this.g;
        sr6Var.z = this.z;
        sr6Var.M = this.M;
        sr6Var.N = this.N;
        sr6Var.V = this.V;
        sr6Var.W = this.W;
        sr6Var.m = this.m;
        sr6Var.P = this.P;
        return sr6Var;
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
            return !vja.e1;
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
                rr6 rr6Var = this.Z;
                if (rr6Var != null) {
                    b0.cancelRunnable(rr6Var);
                    this.Z = null;
                }
                bq3 bq3Var = c0;
                if (bq3Var == null) {
                    bq3Var = new bq3("livePhotoUrgentQueue", true);
                    c0 = bq3Var;
                }
                bq3Var.postRunnable(new rr6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            bq3 bq3Var2 = b0;
            if (bq3Var2 == null) {
                bq3Var2 = new bq3("livePhotoQueue", true);
                b0 = bq3Var2;
            }
            rr6 rr6Var2 = new rr6(this, (byte) 0);
            this.Z = rr6Var2;
            bq3Var2.postRunnable(rr6Var2);
        }
        return false;
    }

    public final void k() {
        dz0 dz0Var;
        bi2 bi2Var;
        long currentTimeMillis = System.currentTimeMillis();
        yk7 yk7Var = null;
        try {
            dz0Var = dz0.b(new File(this.I));
        } catch (Exception e) {
            ae4.g(e, true);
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
                String b = new f74(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        bi2Var = fod.a(b);
                    } catch (NumberFormatException | XmlPullParserException | p28 unused) {
                        ald.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        bi2Var = null;
                    }
                    if (bi2Var != null) {
                        ce9 ce9Var = (ce9) bi2Var.c;
                        yk7 yk7Var2 = null;
                        for (int i = 0; i < ce9Var.d; i++) {
                            yk7 yk7Var3 = (yk7) ce9Var.get(i);
                            String str = yk7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                yk7Var = yk7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                yk7Var2 = yk7Var3;
                            }
                        }
                        if (yk7Var != null && yk7Var2 != null && yk7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - yk7Var2.c;
                                this.P = bi2Var.b;
                            } catch (Exception e2) {
                                ae4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ae4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        mm9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sr6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public sr6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
