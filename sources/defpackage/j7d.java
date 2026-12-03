package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.b;
import org.telegram.utils.twidget.z;
public final class j7d {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public qaf d;
    public z e;
    public s7d f;
    public o7d g;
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

    public j7d(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, u7d.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = u7d.d(this.l);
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
                zVar.d = new v6d(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new v6d(null);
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
        p7d.a.execute(new axc(zVar, this.i, (byte) 5));
    }

    public final void b(int i, String str, long j) {
        boolean z;
        byte[] bytes;
        z zVar = this.e;
        if (zVar != null) {
            v6d v6dVar = zVar.d;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            synchronized (v6dVar) {
                if (v6dVar.j && z) {
                    v6dVar.h = SystemClock.elapsedRealtime();
                }
                v6dVar.j = false;
                v6dVar.i = false;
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
            s7d s7dVar = zVar.N;
            if (s7dVar == null || (((i = zVar.M) != 0 && Math.abs(s7dVar.d - i) > 1) || !s7dVar.a())) {
                zVar.K = true;
                zVar.c.g(zVar.v);
            }
        }
    }

    public final s7d d() {
        s7d s7dVar;
        z zVar = this.e;
        if (zVar == null) {
            s7dVar = null;
        } else {
            s7dVar = zVar.N;
        }
        if (s7dVar != null && (this.f == null || zVar.B)) {
            return s7dVar;
        }
        s7d s7dVar2 = this.f;
        if (s7dVar2 != null && Math.abs(s7dVar2.d - this.i) <= 1) {
            return this.f;
        }
        if (s7dVar != null) {
            return s7dVar;
        }
        return this.f;
    }

    public final boolean e() {
        s7d s7dVar;
        z zVar = this.e;
        if (zVar != null && (s7dVar = zVar.N) != null) {
            if (s7dVar.h || zVar.F) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean f() {
        z zVar;
        s7d s7dVar;
        if (this.q != this.p && (zVar = this.e) != null && (s7dVar = zVar.N) != null) {
            if (s7dVar.h || zVar.F) {
                this.q = this.p;
                if (this.d != null) {
                    c7d.b();
                    z6d g = c7d.g(this);
                    if (g != null) {
                        c7d.s(g);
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
            ve4.d("widget " + this.a + ": " + str);
        }
        o7d o7dVar = this.g;
        if (o7dVar != null) {
            o7dVar.a.i();
        }
    }

    public final void h(z zVar) {
        s7d s7dVar;
        Object[] objArr;
        z6d g;
        o7d o7dVar;
        if (zVar == this.e && (s7dVar = zVar.N) != null) {
            if (this.f == null || zVar.B) {
                this.f = null;
                this.j = s7dVar.d;
                boolean z = s7dVar.i;
                boolean z2 = false;
                if (z != this.k) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                this.k = z;
                int max = Math.max(1, s7dVar.e);
                if (max != this.h) {
                    z2 = true;
                }
                this.h = max;
                o7d o7dVar2 = this.g;
                if (o7dVar2 != null) {
                    n7d n7dVar = o7dVar2.a;
                    if (z2) {
                        n7dVar.k();
                    }
                    n7dVar.i();
                }
                if ((z2 || objArr != null) && this.d != null && (g = c7d.g(this)) != null && this.h > 0) {
                    int e = c7d.e(this.j);
                    int max2 = Math.max(50, Math.min(600, c7d.e(this.h)));
                    boolean z3 = this.k;
                    if (e > 0 && g.f == 0 && !g.k && !g.o && c7d.k(g.a()).a(e, max2, z3)) {
                        pj7 a0 = pj7.a0(g.b);
                        a0.a.b(new hh7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                    }
                    xr9 xr9Var = g.w;
                    if (xr9Var != null) {
                        xr9Var.q0("frame off screen");
                    }
                }
                if (f() && !z2 && (o7dVar = this.g) != null) {
                    n7d n7dVar2 = o7dVar.a;
                    n7dVar2.k();
                    n7dVar2.i();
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
        pl.e3(new i7d(this, (byte) 0));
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
            s7d d = d();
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
                    s7d s7dVar = zVar.O;
                    if (s7dVar != null) {
                        s7dVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    p7d.a.execute(new hwa(zVar, j, (byte) 9));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                qaf qafVar = this.d;
                if (qafVar != null) {
                    qafVar.getClass();
                    c7d.F();
                }
            }
        }
    }
}
