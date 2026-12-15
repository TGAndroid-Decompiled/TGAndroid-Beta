package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class tu6 extends lu6 {
    public static tr3 b0;
    public static tr3 c0;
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
    public su6 Z;
    public ArrayList a0;

    public tu6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final tu6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        tu6 tu6Var = new tu6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        tu6Var.K = this.K;
        tu6Var.L = this.L;
        tu6Var.M = this.M;
        tu6Var.N = this.N;
        tu6Var.R = this.R;
        tu6Var.S = this.S;
        tu6Var.T = this.T;
        tu6Var.U = this.U;
        tu6Var.O = this.O;
        tu6Var.a = this.a;
        tu6Var.c = this.c;
        tu6Var.h = this.h;
        tu6Var.i = this.i;
        tu6Var.j = this.j;
        tu6Var.k = this.k;
        tu6Var.l = this.l;
        tu6Var.n = this.n;
        tu6Var.o = this.o;
        tu6Var.p = this.p;
        tu6Var.q = this.q;
        tu6Var.r = this.r;
        tu6Var.s = this.s;
        tu6Var.t = this.t;
        tu6Var.u = this.u;
        tu6Var.v = this.v;
        tu6Var.w = this.w;
        tu6Var.m = this.m;
        tu6Var.x = this.x;
        tu6Var.A = this.A;
        tu6Var.g = this.g;
        tu6Var.z = this.z;
        tu6Var.M = this.M;
        tu6Var.N = this.N;
        tu6Var.V = this.V;
        tu6Var.W = this.W;
        tu6Var.m = this.m;
        tu6Var.P = this.P;
        return tu6Var;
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
            return !goa.e1;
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
                su6 su6Var = this.Z;
                if (su6Var != null) {
                    b0.cancelRunnable(su6Var);
                    this.Z = null;
                }
                tr3 tr3Var = c0;
                if (tr3Var == null) {
                    tr3Var = new tr3("livePhotoUrgentQueue", true);
                    c0 = tr3Var;
                }
                tr3Var.postRunnable(new su6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            tr3 tr3Var2 = b0;
            if (tr3Var2 == null) {
                tr3Var2 = new tr3("livePhotoQueue", true);
                b0 = tr3Var2;
            }
            su6 su6Var2 = new su6(this, (byte) 0);
            this.Z = su6Var2;
            tr3Var2.postRunnable(su6Var2);
        }
        return false;
    }

    public final void k() {
        a01 a01Var;
        jj2 jj2Var;
        long currentTimeMillis = System.currentTimeMillis();
        yn7 yn7Var = null;
        try {
            a01Var = a01.b(new File(this.I));
        } catch (Exception e) {
            bg4.g(e, true);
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
                String b = new w84(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        jj2Var = ntd.a(b);
                    } catch (NumberFormatException | XmlPullParserException | v68 unused) {
                        jqd.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        jj2Var = null;
                    }
                    if (jj2Var != null) {
                        ii9 ii9Var = (ii9) jj2Var.c;
                        yn7 yn7Var2 = null;
                        for (int i = 0; i < ii9Var.d; i++) {
                            yn7 yn7Var3 = (yn7) ii9Var.get(i);
                            String str = yn7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                yn7Var = yn7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                yn7Var2 = yn7Var3;
                            }
                        }
                        if (yn7Var != null && yn7Var2 != null && yn7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - yn7Var2.c;
                                this.P = jj2Var.b;
                            } catch (Exception e2) {
                                bg4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                bg4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        ps9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tu6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public tu6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
