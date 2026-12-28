package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class uu6 extends ou6 {
    public static js3 b0;
    public static js3 c0;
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
    public tu6 Z;
    public ArrayList a0;

    public uu6(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final uu6 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        uu6 uu6Var = new uu6(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        uu6Var.K = this.K;
        uu6Var.L = this.L;
        uu6Var.M = this.M;
        uu6Var.N = this.N;
        uu6Var.R = this.R;
        uu6Var.S = this.S;
        uu6Var.T = this.T;
        uu6Var.U = this.U;
        uu6Var.O = this.O;
        uu6Var.a = this.a;
        uu6Var.c = this.c;
        uu6Var.h = this.h;
        uu6Var.i = this.i;
        uu6Var.j = this.j;
        uu6Var.k = this.k;
        uu6Var.l = this.l;
        uu6Var.n = this.n;
        uu6Var.o = this.o;
        uu6Var.p = this.p;
        uu6Var.q = this.q;
        uu6Var.r = this.r;
        uu6Var.s = this.s;
        uu6Var.t = this.t;
        uu6Var.u = this.u;
        uu6Var.v = this.v;
        uu6Var.w = this.w;
        uu6Var.m = this.m;
        uu6Var.x = this.x;
        uu6Var.A = this.A;
        uu6Var.g = this.g;
        uu6Var.z = this.z;
        uu6Var.M = this.M;
        uu6Var.N = this.N;
        uu6Var.V = this.V;
        uu6Var.W = this.W;
        uu6Var.m = this.m;
        uu6Var.P = this.P;
        return uu6Var;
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
            return !fna.e1;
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
                tu6 tu6Var = this.Z;
                if (tu6Var != null) {
                    b0.cancelRunnable(tu6Var);
                    this.Z = null;
                }
                js3 js3Var = c0;
                if (js3Var == null) {
                    js3Var = new js3("livePhotoUrgentQueue", true);
                    c0 = js3Var;
                }
                js3Var.postRunnable(new tu6(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            js3 js3Var2 = b0;
            if (js3Var2 == null) {
                js3Var2 = new js3("livePhotoQueue", true);
                b0 = js3Var2;
            }
            tu6 tu6Var2 = new tu6(this, (byte) 0);
            this.Z = tu6Var2;
            js3Var2.postRunnable(tu6Var2);
        }
        return false;
    }

    public final void k() {
        h01 h01Var;
        ti2 ti2Var;
        long currentTimeMillis = System.currentTimeMillis();
        xn7 xn7Var = null;
        try {
            h01Var = h01.b(new File(this.I));
        } catch (Exception e) {
            tg4.g(e, true);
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
                String b = new e94(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        ti2Var = ggg.a(b);
                    } catch (c78 | NumberFormatException | XmlPullParserException unused) {
                        cdg.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        ti2Var = null;
                    }
                    if (ti2Var != null) {
                        oh9 oh9Var = (oh9) ti2Var.c;
                        xn7 xn7Var2 = null;
                        for (int i = 0; i < oh9Var.d; i++) {
                            xn7 xn7Var3 = (xn7) oh9Var.get(i);
                            String str = xn7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                xn7Var = xn7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                xn7Var2 = xn7Var3;
                            }
                        }
                        if (xn7Var != null && xn7Var2 != null && xn7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - xn7Var2.c;
                                this.P = ti2Var.b;
                            } catch (Exception e2) {
                                tg4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                tg4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        g59.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.uu6.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public uu6(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
