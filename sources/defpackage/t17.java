package defpackage;

import android.util.Pair;
import java.io.File;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.xmlpull.v1.XmlPullParserException;
public final class t17 extends m17 {
    public static kv3 b0;
    public static kv3 c0;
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
    public s17 Z;
    public ArrayList a0;

    public t17(int i, String str, int i2, boolean z, int i3, int i4) {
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

    public final t17 clone() {
        int i = this.B;
        int i2 = this.C;
        long j = this.D;
        String str = this.I;
        t17 t17Var = new t17(i, i2, this.J, this.E, this.F, this.G, j, this.H, str, this.b);
        t17Var.K = this.K;
        t17Var.L = this.L;
        t17Var.M = this.M;
        t17Var.N = this.N;
        t17Var.R = this.R;
        t17Var.S = this.S;
        t17Var.T = this.T;
        t17Var.U = this.U;
        t17Var.O = this.O;
        t17Var.a = this.a;
        t17Var.c = this.c;
        t17Var.h = this.h;
        t17Var.i = this.i;
        t17Var.j = this.j;
        t17Var.k = this.k;
        t17Var.l = this.l;
        t17Var.n = this.n;
        t17Var.o = this.o;
        t17Var.p = this.p;
        t17Var.q = this.q;
        t17Var.r = this.r;
        t17Var.s = this.s;
        t17Var.t = this.t;
        t17Var.u = this.u;
        t17Var.v = this.v;
        t17Var.w = this.w;
        t17Var.m = this.m;
        t17Var.x = this.x;
        t17Var.A = this.A;
        t17Var.g = this.g;
        t17Var.z = this.z;
        t17Var.M = this.M;
        t17Var.N = this.N;
        t17Var.V = this.V;
        t17Var.W = this.W;
        t17Var.m = this.m;
        t17Var.P = this.P;
        return t17Var;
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
            return !pxa.e1;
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
                s17 s17Var = this.Z;
                if (s17Var != null) {
                    b0.cancelRunnable(s17Var);
                    this.Z = null;
                }
                kv3 kv3Var = c0;
                if (kv3Var == null) {
                    kv3Var = new kv3("livePhotoUrgentQueue", true);
                    c0 = kv3Var;
                }
                kv3Var.postRunnable(new s17(this, (byte) 0));
            }
        } else if (!this.X) {
            this.X = true;
            kv3 kv3Var2 = b0;
            if (kv3Var2 == null) {
                kv3Var2 = new kv3("livePhotoQueue", true);
                b0 = kv3Var2;
            }
            s17 s17Var2 = new s17(this, (byte) 0);
            this.Z = s17Var2;
            kv3Var2.postRunnable(s17Var2);
        }
        return false;
    }

    public final void k() {
        i11 i11Var;
        gl2 gl2Var;
        long currentTimeMillis = System.currentTimeMillis();
        av7 av7Var = null;
        try {
            i11Var = i11.b(new File(this.I));
        } catch (Exception e) {
            mk4.g(e, true);
            i11Var = null;
        }
        if (i11Var != null) {
            long j = i11Var.a;
            if (j > 0) {
                this.b = true;
                this.W = true;
                this.m = j;
                this.P = i11Var.b;
            }
        } else {
            try {
                String b = new tc4(new File(this.I)).b("Xmp");
                if (b != null) {
                    try {
                        gl2Var = ypf.a(b);
                    } catch (NumberFormatException | XmlPullParserException | we8 unused) {
                        rmf.g("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
                        gl2Var = null;
                    }
                    if (gl2Var != null) {
                        tq9 tq9Var = (tq9) gl2Var.c;
                        av7 av7Var2 = null;
                        for (int i = 0; i < tq9Var.d; i++) {
                            av7 av7Var3 = (av7) tq9Var.get(i);
                            String str = av7Var3.b;
                            if ("Primary".equalsIgnoreCase(str)) {
                                av7Var = av7Var3;
                            } else if ("MotionPhoto".equalsIgnoreCase(str)) {
                                av7Var2 = av7Var3;
                            }
                        }
                        if (av7Var != null && av7Var2 != null && av7Var2.c > 0) {
                            try {
                                this.b = true;
                                this.W = true;
                                this.m = new File(this.I).length() - av7Var2.c;
                                this.P = gl2Var.b;
                            } catch (Exception e2) {
                                mk4.g(e2, true);
                            }
                        }
                    }
                }
            } catch (Exception e3) {
                mk4.g(e3, true);
                this.W = false;
            }
        }
        StringBuilder sb = new StringBuilder("parsed isLivePhoto()=");
        sb.append(this.W);
        sb.append(" in ");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        de9.r("ms", sb);
    }

    public final void l() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.t17.l():void");
    }

    public final void m(Pair pair) {
        this.J = ((Integer) pair.first).intValue();
        this.K = ((Integer) pair.second).intValue();
    }

    public t17(int i, int i2, int i3, int i4, int i5, int i6, long j, long j2, String str, boolean z) {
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
