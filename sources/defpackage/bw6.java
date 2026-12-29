package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class bw6 extends uv6 {
    public static ks3 b0;
    public static ks3 c0;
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
    public aw6 Z;
    public ArrayList a0;

    public bw6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final bw6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        bw6 bw6Var = new bw6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        bw6Var.K = this.K;
        bw6Var.L = this.L;
        bw6Var.M = this.M;
        bw6Var.N = this.N;
        bw6Var.R = this.R;
        bw6Var.S = this.S;
        bw6Var.T = this.T;
        bw6Var.U = this.U;
        bw6Var.O = this.O;
        bw6Var.a = this.a;
        bw6Var.c = this.c;
        bw6Var.h = this.h;
        bw6Var.i = this.i;
        bw6Var.j = this.j;
        bw6Var.k = this.k;
        bw6Var.l = this.l;
        bw6Var.n = this.n;
        bw6Var.o = this.o;
        bw6Var.p = this.p;
        bw6Var.q = this.q;
        bw6Var.r = this.r;
        bw6Var.s = this.s;
        bw6Var.t = this.t;
        bw6Var.u = this.u;
        bw6Var.v = this.v;
        bw6Var.w = this.w;
        bw6Var.m = this.m;
        bw6Var.x = this.x;
        bw6Var.A = this.A;
        bw6Var.g = this.g;
        bw6Var.z = this.z;
        bw6Var.M = this.M;
        bw6Var.N = this.N;
        bw6Var.V = this.V;
        bw6Var.W = this.W;
        bw6Var.m = this.m;
        bw6Var.P = this.P;
        return bw6Var;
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
            return !apa.e1;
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
                aw6 aw6Var = this.Z;
                if (aw6Var != null) {
                    b0.cancelRunnable(aw6Var);
                    this.Z = null;
                }
                ks3 ks3Var = c0;
                if (ks3Var == null) {
                    ks3Var = new ks3("livePhotoUrgentQueue", true);
                    c0 = ks3Var;
                }
                ks3Var.postRunnable(new aw6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            ks3 ks3Var2 = b0;
            if (ks3Var2 == null) {
                ks3Var2 = new ks3("livePhotoQueue", true);
                b0 = ks3Var2;
            }
            aw6 aw6Var2 = new aw6(this, (byte) 0);
            this.Z = aw6Var2;
            ks3Var2.postRunnable(aw6Var2);
        }
        return false;
    }

    public final void k() {
        h01 h01Var;
        ui2 ui2Var;
        long currentTimeMillis = System.currentTimeMillis();
        cp7 cp7Var = null;
        try {
            h01Var = h01.b(new File(this.I));
        } catch (Exception e) {
            ug4.g(e, true);
            h01Var = null;
        }
        if (h01Var != null) {
            long j = h01Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = h01Var.b;
            }
        } else {
            try {
                String b = new f94(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ui2Var = zjg.a(b);
                    } catch (NumberFormatException | XmlPullParserException | u88 unused) {
                        tgg.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ui2Var = null;
                    }
                    if (ui2Var != null) {
                        gj9 gj9Var = (gj9) ui2Var.c;
                        cp7 cp7Var2 = null;
                        for (int i = 0; i < gj9Var.d; i++) {
                            cp7 cp7Var3 = (cp7) gj9Var.get(i);
                            String str = cp7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                cp7Var = cp7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                cp7Var2 = cp7Var3;
                            }
                        }
                        if (cp7Var != null && cp7Var2 != null && cp7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - cp7Var2.c;
                                this.P = ui2Var.b;
                            } catch (Exception e2) {
                                ug4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                ug4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        y69.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bw6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public bw6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
