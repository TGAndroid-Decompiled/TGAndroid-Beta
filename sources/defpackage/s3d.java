package defpackage;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.MotionEvent;
import org.telegram.utils.twidget.p;
import org.telegram.utils.twidget.z;
public final class s3d {
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public byte H;
    public int I;
    public float J;
    public float K;
    public int L;
    public long M;
    public float N;
    public float O;
    public float P;
    public float Q;
    public int R;
    public final r3d a;
    public final float b;
    public final Handler c = new Handler(Looper.getMainLooper());
    public final Paint d;
    public final Matrix e;
    public final float[] f;
    public final float[] g;
    private final Path h;
    public final RectF i;
    public final float[] j;
    public final q3d k;
    public final q3d l;
    public final p m;
    public final q3d n;
    public x3d o;
    public n3d p;
    public boolean q;
    public boolean r;
    public long s;
    public long t;
    public float u;
    public float v;
    public boolean w;
    public boolean x;
    public boolean y;
    public boolean z;

    public s3d(r3d r3dVar, float f) {
        Paint paint = new Paint(1);
        this.d = paint;
        this.e = new Matrix();
        this.f = new float[9];
        this.g = new float[7];
        this.h = new Path();
        this.i = new RectF();
        this.j = new float[8];
        this.k = new Runnable(this) {
            public final s3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                n3d n3dVar;
                byte b = r2;
                s3d s3dVar = this.b;
                switch (b) {
                    case 0:
                        s3dVar.l(false, false, false);
                        return;
                    case 1:
                        if (s3dVar.w && s3dVar.x) {
                            s3dVar.a(s3dVar.m.f(SystemClock.uptimeMillis()));
                            s3dVar.p();
                            return;
                        }
                        return;
                    default:
                        if (s3dVar.o != null && (n3dVar = s3dVar.p) != null) {
                            x3d d = n3dVar.d();
                            x3d x3dVar = s3dVar.o;
                            if (d == x3dVar) {
                                x3dVar.a.f();
                                s3dVar.a.f();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.l = new Runnable(this) {
            public final s3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                n3d n3dVar;
                byte b = r2;
                s3d s3dVar = this.b;
                switch (b) {
                    case 0:
                        s3dVar.l(false, false, false);
                        return;
                    case 1:
                        if (s3dVar.w && s3dVar.x) {
                            s3dVar.a(s3dVar.m.f(SystemClock.uptimeMillis()));
                            s3dVar.p();
                            return;
                        }
                        return;
                    default:
                        if (s3dVar.o != null && (n3dVar = s3dVar.p) != null) {
                            x3d d = n3dVar.d();
                            x3d x3dVar = s3dVar.o;
                            if (d == x3dVar) {
                                x3dVar.a.f();
                                s3dVar.a.f();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.m = new Object();
        this.n = new Runnable(this) {
            public final s3d b;

            {
                this.b = this;
            }

            @Override
            public final void run() {
                n3d n3dVar;
                byte b = r2;
                s3d s3dVar = this.b;
                switch (b) {
                    case 0:
                        s3dVar.l(false, false, false);
                        return;
                    case 1:
                        if (s3dVar.w && s3dVar.x) {
                            s3dVar.a(s3dVar.m.f(SystemClock.uptimeMillis()));
                            s3dVar.p();
                            return;
                        }
                        return;
                    default:
                        if (s3dVar.o != null && (n3dVar = s3dVar.p) != null) {
                            x3d d = n3dVar.d();
                            x3d x3dVar = s3dVar.o;
                            if (d == x3dVar) {
                                x3dVar.a.f();
                                s3dVar.a.f();
                                return;
                            }
                            return;
                        }
                        return;
                }
            }
        };
        this.L = -1;
        this.a = r3dVar;
        this.b = f;
        paint.setTextSize(f * 14.0f);
        paint.setColor(-8355712);
    }

    public static int k(MotionEvent motionEvent) {
        int i;
        int i2;
        int i3;
        int metaState = motionEvent.getMetaState();
        int i4 = 0;
        if ((metaState & 2) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        if ((metaState & 4096) != 0) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        int i5 = i | i2;
        if ((65536 & metaState) != 0) {
            i3 = 4;
        } else {
            i3 = 0;
        }
        int i6 = i5 | i3;
        if ((metaState & 1) != 0) {
            i4 = 8;
        }
        return i6 | i4;
    }

    public final void a(int i) {
        if (i != -1) {
            this.L = i;
            if ((i & 32) != 0 && !this.A) {
                this.A = true;
                n3d n3dVar = this.p;
                float f = this.P;
                float f2 = this.Q;
                boolean z = this.E;
                int i2 = this.I;
                byte b = this.H;
                z zVar = n3dVar.e;
                if (zVar != null) {
                    zVar.i(3, f, f2, 0, true, z, i2, b);
                }
            }
            int i3 = i & 3;
            r3d r3dVar = this.a;
            if (i3 == 2) {
                h();
                if (((i >> 6) & 7) == 1 && !this.D) {
                    this.D = true;
                    r3dVar.d();
                }
            } else if (i3 == 1 && o() && !this.C) {
                if (this.B) {
                    r3dVar.b(true);
                } else {
                    i();
                }
            }
        }
    }

    public final void b(n3d n3dVar) {
        if (this.p != n3dVar) {
            r();
            this.p = n3dVar;
            if (n3dVar == null) {
                return;
            }
            n3dVar.g = this;
            n3dVar.l(this.q);
        }
    }

    public final boolean c(android.graphics.Canvas r26, int r27) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3d.c(android.graphics.Canvas, int):boolean");
    }

    public final void d() {
        if (!this.F) {
            return;
        }
        this.F = false;
        n3d n3dVar = this.p;
        if (n3dVar != null && !this.r) {
            float f = this.J;
            float f2 = this.K;
            z zVar = n3dVar.e;
            if (zVar != null) {
                long j = zVar.v;
                if (!zVar.A && j != 0) {
                    zVar.c.e(j, 1, f, f2, 0);
                }
            }
        }
        this.a.setCursor("auto");
    }

    public final void e() {
        q3d q3dVar = this.k;
        Handler handler = this.c;
        handler.removeCallbacks(q3dVar);
        handler.removeCallbacks(this.l);
        this.w = false;
        this.x = false;
    }

    public final void f() {
        n3d n3dVar;
        if (this.G) {
            this.G = false;
            this.A = true;
        }
        if (this.w && !this.A && (n3dVar = this.p) != null) {
            this.A = true;
            float f = this.P;
            float f2 = this.Q;
            boolean z = this.E;
            int i = this.I;
            byte b = this.H;
            z zVar = n3dVar.e;
            if (zVar != null) {
                zVar.i(3, f, f2, 0, true, z, i, b);
            }
        }
    }

    public final void g() {
        if (this.G) {
            this.G = false;
            n3d n3dVar = this.p;
            if (n3dVar != null) {
                float f = this.N;
                float f2 = this.O;
                boolean z = this.E;
                int i = this.I;
                byte b = this.H;
                z zVar = n3dVar.e;
                if (zVar != null) {
                    zVar.i(0, f, f2, 0, true, z, i, b);
                }
            }
        }
    }

    public final void h() {
        if (!this.C) {
            this.C = true;
            if (this.B) {
                this.a.b(false);
            }
        }
    }

    public final void i() {
        if (!this.B && !this.C) {
            this.B = true;
            this.a.b(true);
        }
    }

    public final float j(float f) {
        int i;
        if (sc6.a0 && (i = this.R) > 0) {
            return (i / this.b) - f;
        }
        return f;
    }

    public final void l(boolean z, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        if (this.w && !this.x) {
            this.c.removeCallbacks(this.k);
            this.x = true;
            int b = this.m.b(this.M, j(this.N), this.O, z, z2, z3, this.E, this.H);
            boolean z6 = false;
            if ((b & 2048) != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (z && !z4) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.y = z5;
            if (z3 && !z4) {
                z6 = true;
            }
            this.z = z6;
            a(b);
            if (this.P != this.N || this.Q != this.O) {
                a(this.m.d(SystemClock.uptimeMillis(), j(this.P), this.Q));
            }
            if (!this.y && !this.z && !this.E) {
                h();
            } else {
                i();
                if ((this.y || this.E) && !this.C) {
                    this.a.b(true);
                }
            }
            p();
        }
    }

    public final void m(MotionEvent motionEvent, boolean z) {
        n3d n3dVar;
        z zVar;
        float f = this.b;
        int actionMasked = motionEvent.getActionMasked();
        if (z && actionMasked != 10 && (n3dVar = this.p) != null && !this.r && (zVar = n3dVar.e) != null && zVar.I) {
            this.F = true;
            this.J = motionEvent.getX() / f;
            float y = motionEvent.getY() / f;
            this.K = y;
            n3d n3dVar2 = this.p;
            float f2 = this.J;
            int k = k(motionEvent);
            z zVar2 = n3dVar2.e;
            if (zVar2 != null) {
                long j = zVar2.v;
                if (!zVar2.A && j != 0) {
                    zVar2.c.e(j, 0, f2, y, k);
                    return;
                }
                return;
            }
            return;
        }
        d();
    }

    public final boolean n(android.view.MotionEvent r21) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s3d.n(android.view.MotionEvent):boolean");
    }

    public final boolean o() {
        int i = this.L;
        int i2 = (i >> 2) & 7;
        if ((i & 3) == 1) {
            if (i2 == 4 || i2 == 5 || i2 == 3) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void p() {
        Handler handler = this.c;
        q3d q3dVar = this.l;
        handler.removeCallbacks(q3dVar);
        double c = this.m.c();
        if (this.w && c >= 0.0d) {
            handler.postDelayed(q3dVar, Math.max(0L, ((long) Math.ceil(c)) - SystemClock.uptimeMillis()));
        }
    }

    public final void q(boolean z) {
        if (this.q != z) {
            this.q = z;
            n3d n3dVar = this.p;
            if (n3dVar != null && !this.r) {
                n3dVar.l(z);
            }
        }
    }

    public final void r() {
        if (this.p == null) {
            return;
        }
        if (this.r) {
            this.r = false;
            this.p = null;
            return;
        }
        f();
        d();
        this.p.l(false);
        n3d n3dVar = this.p;
        if (n3dVar.g == this) {
            n3dVar.g = null;
        }
        this.p = null;
        this.c.removeCallbacks(this.n);
        this.o = null;
        e();
        this.m.e();
    }
}
