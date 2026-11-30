package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.b;
import org.telegram.utils.twidget.z;
public final class n3d {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public w6f d;
    public z e;
    public x3d f;
    public s3d g;
    public int h;
    public int i;
    public int j;
    public boolean k;
    public boolean m;
    public boolean n;
    public boolean o;
    public int p;
    public int q;
    public String r;
    public String s;
    public String t;
    public volatile String w;
    public boolean x;
    public boolean y;
    public boolean z;
    public String u = "{}";
    public String v = "{}";
    public boolean l = false;

    public n3d(Context context, String str, String str2) {
        this.c = context.getApplicationContext();
        this.a = str;
        this.b = str2;
    }

    public final void a() {
        z zVar;
        boolean z;
        if (this.n || z.a()) {
            return;
        }
        this.n = true;
        z zVar2 = this.e;
        if (zVar2 != null) {
            zVar2.I = true;
            return;
        }
        String str = this.r;
        if (str == null && this.s == null && this.t == null) {
            zVar = new z(this.c, this.b, z3d.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = z3d.d(this.l);
            }
            zVar = new z(context, str2, str, this.s, this.t);
        }
        String str3 = "{\"data\":" + this.u + ",\"context\":" + this.v + "}";
        boolean z2 = false;
        if (str3 != null) {
            zVar.j = str3;
            try {
                JSONObject optJSONObject = new JSONObject(str3).optJSONObject("context");
                if (optJSONObject != null && "profile".equals(optJSONObject.optString("surface"))) {
                    z = true;
                } else {
                    z = false;
                }
                zVar.e0 = z;
                zVar.d = new b3d(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new b3d(null);
            }
        }
        zVar.f(this.w);
        zVar.z = this.A;
        zVar.R = this;
        zVar.T = this;
        if (this.m && !this.o) {
            z2 = true;
        }
        zVar.g(z2);
        this.e = zVar;
        this.p++;
        t3d.a.execute(new puc(zVar, this.i, (byte) 4));
    }

    public final void b(int i, String str, long j) {
        boolean z;
        byte[] bytes;
        z zVar = this.e;
        if (zVar != null) {
            b3d b3dVar = zVar.d;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            synchronized (b3dVar) {
                if (b3dVar.j && z) {
                    b3dVar.h = SystemClock.elapsedRealtime();
                }
                b3dVar.j = false;
                b3dVar.i = false;
            }
            long j2 = zVar.v;
            if (!zVar.A && j2 != 0) {
                b bVar = zVar.c;
                if (str == null) {
                    bytes = null;
                } else {
                    bytes = str.getBytes(StandardCharsets.UTF_8);
                }
                bVar.a(j2, j, i, bytes);
            }
        }
    }

    public final void c() {
        int i;
        z zVar = this.e;
        if (zVar != null && !zVar.A && zVar.v != 0 && !zVar.K) {
            x3d x3dVar = zVar.N;
            if (x3dVar == null || (((i = zVar.M) != 0 && Math.abs(x3dVar.d - i) > 1) || !x3dVar.a())) {
                zVar.K = true;
                zVar.c.g(zVar.v);
            }
        }
    }

    public final x3d d() {
        x3d x3dVar;
        z zVar = this.e;
        if (zVar == null) {
            x3dVar = null;
        } else {
            x3dVar = zVar.N;
        }
        if (x3dVar != null && (this.f == null || zVar.B)) {
            return x3dVar;
        }
        x3d x3dVar2 = this.f;
        if (x3dVar2 != null && Math.abs(x3dVar2.d - this.i) <= 1) {
            return this.f;
        }
        if (x3dVar != null) {
            return x3dVar;
        }
        return this.f;
    }

    public final boolean e() {
        x3d x3dVar;
        z zVar = this.e;
        if (zVar != null && (x3dVar = zVar.N) != null) {
            if (x3dVar.h || zVar.F) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean f() {
        z zVar;
        x3d x3dVar;
        if (this.q != this.p && (zVar = this.e) != null && (x3dVar = zVar.N) != null) {
            if (x3dVar.h || zVar.F) {
                this.q = this.p;
                if (this.d != null) {
                    h3d.b();
                    e3d g = h3d.g(this);
                    if (g != null) {
                        h3d.s(g);
                        return true;
                    }
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    public final void g(String str) {
        if (this.d != null) {
            yc4.d("widget " + this.a + ": " + str);
        }
        s3d s3dVar = this.g;
        if (s3dVar != null) {
            s3dVar.a.f();
        }
    }

    public final void h(z zVar) {
        x3d x3dVar;
        Object[] objArr;
        e3d g;
        s3d s3dVar;
        if (zVar == this.e && (x3dVar = zVar.N) != null) {
            if (this.f == null || zVar.B) {
                this.f = null;
                this.j = x3dVar.d;
                boolean z = x3dVar.i;
                boolean z2 = false;
                if (z != this.k) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                this.k = z;
                int max = Math.max(1, x3dVar.e);
                if (max != this.h) {
                    z2 = true;
                }
                this.h = max;
                s3d s3dVar2 = this.g;
                if (s3dVar2 != null) {
                    r3d r3dVar = s3dVar2.a;
                    if (z2) {
                        r3dVar.h();
                    }
                    r3dVar.f();
                }
                if ((z2 || objArr != null) && this.d != null && (g = h3d.g(this)) != null && this.h > 0) {
                    int e = h3d.e(this.j);
                    int max2 = Math.max(50, Math.min(600, h3d.e(this.h)));
                    boolean z3 = this.k;
                    if (e > 0 && g.f == 0 && !g.k && !g.o && h3d.k(g.a()).a(e, max2, z3)) {
                        rg7 a0 = rg7.a0(g.b);
                        a0.a.c(new ie7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                    }
                    vo9 vo9Var = g.w;
                    if (vo9Var != null) {
                        vo9Var.o0("frame off screen");
                    }
                }
                if (f() && !z2 && (s3dVar = this.g) != null) {
                    r3d r3dVar2 = s3dVar.a;
                    r3dVar2.h();
                    r3dVar2.f();
                }
            }
        }
    }

    public final void i(String str) {
        if (str != null && !str.equals(this.u)) {
            this.u = str;
            z zVar = this.e;
            if (zVar != null) {
                long j = zVar.v;
                if (!zVar.A && j != 0) {
                    zVar.c.c(j, str.getBytes(StandardCharsets.UTF_8));
                }
            }
        }
    }

    public final synchronized void j(float f, float f2, boolean z) {
        boolean z2;
        if (f > 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (this.x && z2 == this.y) {
                return;
            }
        }
        this.x = z;
        this.y = z2;
        String format = String.format(Locale.US, "{\"top\":0,\"right\":0,\"bottom\":%.2f,\"left\":0,\"cornerLeft\":0,\"cornerRight\":%.2f}", Float.valueOf(f), Float.valueOf(f2));
        if (format.equals(this.w)) {
            return;
        }
        this.w = format;
        gl.d3(new m3d(this, (byte) 0));
    }

    public final void k(String str) {
        if (str != null && !str.equals(this.r)) {
            this.r = str;
            this.l = str.contains("\"dark\"");
            z zVar = this.e;
            if (zVar != null && !zVar.A && str != null && !str.equals(zVar.H)) {
                zVar.H = str;
                str.contains("\"dark\"");
                long j = zVar.v;
                if (j != 0) {
                    zVar.c.i(j, str.getBytes(StandardCharsets.UTF_8));
                }
            }
        }
    }

    public final void l(boolean z) {
        boolean z2;
        this.m = z;
        z zVar = this.e;
        if (zVar != null) {
            if (z && !this.o) {
                z2 = true;
            } else {
                z2 = false;
            }
            zVar.g(z2);
        }
    }

    public final void m(int i) {
        if (i > 0 && i != this.i) {
            this.i = i;
            z zVar = this.e;
            if (zVar != null && i > 0 && i != zVar.M && !zVar.A) {
                zVar.M = i;
                long j = zVar.v;
                if (j != 0) {
                    zVar.c.m(j, i / zVar.l);
                }
            }
        }
    }

    public final void n() {
        this.n = false;
        if (this.e != null) {
            x3d d = d();
            if (d != null) {
                this.f = d;
            }
            z zVar = this.e;
            if (!zVar.A) {
                zVar.A = true;
                zVar.R = null;
                zVar.a.removeCallbacks(zVar.W);
                zVar.a.removeCallbacks(zVar.V);
                zVar.a.removeCallbacks(zVar.X);
                zVar.a.removeCallbacks(zVar.b0);
                if (zVar.J) {
                    Choreographer.getInstance().removeFrameCallback(zVar.Y);
                }
                zVar.J = false;
                synchronized (zVar.s) {
                    x3d x3dVar = zVar.O;
                    if (x3dVar != null) {
                        x3dVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    t3d.a.execute(new bta(zVar, j, (byte) 9));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                w6f w6fVar = this.d;
                if (w6fVar != null) {
                    w6fVar.getClass();
                    h3d.F();
                }
            }
        }
    }
}
