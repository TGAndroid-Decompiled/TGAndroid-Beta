package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.b;
import org.telegram.utils.twidget.z;
public final class b8f {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public q7f d;
    public z e;
    public k8f f;
    public g8f g;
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

    public b8f(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, m8f.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = m8f.d(this.l);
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
                zVar.d = new m7f(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new m7f(null);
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
        h8f.a.execute(new hhe(zVar, this.i, (byte) 9));
    }

    public final void b(int i, String str, long j) {
        boolean z;
        byte[] bytes;
        z zVar = this.e;
        if (zVar != null) {
            m7f m7fVar = zVar.d;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            synchronized (m7fVar) {
                if (m7fVar.j && z) {
                    m7fVar.h = SystemClock.elapsedRealtime();
                }
                m7fVar.j = false;
                m7fVar.i = false;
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
            k8f k8fVar = zVar.N;
            if (k8fVar == null || (((i = zVar.M) != 0 && Math.abs(k8fVar.d - i) > 1) || !k8fVar.a())) {
                zVar.K = true;
                zVar.c.g(zVar.v);
            }
        }
    }

    public final k8f d() {
        k8f k8fVar;
        z zVar = this.e;
        if (zVar == null) {
            k8fVar = null;
        } else {
            k8fVar = zVar.N;
        }
        if (k8fVar != null && (this.f == null || zVar.B)) {
            return k8fVar;
        }
        k8f k8fVar2 = this.f;
        if (k8fVar2 != null && Math.abs(k8fVar2.d - this.i) <= 1) {
            return this.f;
        }
        if (k8fVar != null) {
            return k8fVar;
        }
        return this.f;
    }

    public final boolean e() {
        k8f k8fVar;
        z zVar = this.e;
        if (zVar != null && (k8fVar = zVar.N) != null) {
            if (k8fVar.h || zVar.F) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean f() {
        z zVar;
        k8f k8fVar;
        if (this.q != this.p && (zVar = this.e) != null && (k8fVar = zVar.N) != null) {
            if (k8fVar.h || zVar.F) {
                this.q = this.p;
                if (this.d != null) {
                    v7f.b();
                    r7f g = v7f.g(this);
                    if (g != null) {
                        v7f.s(g);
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
            mk4.d("widget " + this.a + ": " + str);
        }
        g8f g8fVar = this.g;
        if (g8fVar != null) {
            g8fVar.a.h();
        }
    }

    public final void h(z zVar) {
        k8f k8fVar;
        Object[] objArr;
        r7f g;
        g8f g8fVar;
        if (zVar == this.e && (k8fVar = zVar.N) != null) {
            if (this.f == null || zVar.B) {
                this.f = null;
                this.j = k8fVar.d;
                boolean z = k8fVar.i;
                boolean z2 = false;
                if (z != this.k) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                this.k = z;
                int max = Math.max(1, k8fVar.e);
                if (max != this.h) {
                    z2 = true;
                }
                this.h = max;
                g8f g8fVar2 = this.g;
                if (g8fVar2 != null) {
                    f8f f8fVar = g8fVar2.a;
                    if (z2) {
                        f8fVar.k();
                    }
                    f8fVar.h();
                }
                if ((z2 || objArr != null) && this.d != null && (g = v7f.g(this)) != null && this.h > 0) {
                    int e = v7f.e(this.j);
                    int max2 = Math.max(50, Math.min(600, v7f.e(this.h)));
                    boolean z3 = this.k;
                    if (e > 0 && g.f == 0 && !g.k && !g.o && v7f.k(g.a()).a(e, max2, z3)) {
                        at7 b0 = at7.b0(g.b);
                        b0.a.b(new qq7(b0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                    }
                    s3a s3aVar = g.w;
                    if (s3aVar != null) {
                        s3aVar.q0("frame off screen");
                    }
                }
                if (f() && !z2 && (g8fVar = this.g) != null) {
                    f8f f8fVar2 = g8fVar.a;
                    f8fVar2.k();
                    f8fVar2.h();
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
        an.h3(new a8f(this, (byte) 0));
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
            k8f d = d();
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
                    k8f k8fVar = zVar.O;
                    if (k8fVar != null) {
                        k8fVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    h8f.a.execute(new l6a(zVar, j, (byte) 13));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                q7f q7fVar = this.d;
                if (q7fVar != null) {
                    q7fVar.getClass();
                    v7f.E();
                }
            }
        }
    }
}
