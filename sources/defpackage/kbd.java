package defpackage;

import android.content.Context;
import android.os.SystemClock;
import android.view.Choreographer;
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import org.json.JSONObject;
import org.telegram.utils.twidget.b;
import org.telegram.utils.twidget.z;
public final class kbd {
    public long A;
    public int B;
    public long C;
    public final String a;
    public final String b;
    public final Context c;
    public oef d;
    public z e;
    public tbd f;
    public pbd g;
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

    public kbd(Context context, String str, String str2) {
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
            zVar = new z(this.c, this.b, vbd.d(this.l), null, null);
        } else {
            Context context = this.c;
            String str2 = this.b;
            if (str == null) {
                str = vbd.d(this.l);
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
                zVar.d = new yad(optJSONObject);
            } catch (Exception unused) {
                zVar.d = new yad(null);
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
        qbd.a.execute(new hmc(zVar, this.i, (byte) 9));
    }

    public final void b(int i, String str, long j) {
        boolean z;
        byte[] bytes;
        z zVar = this.e;
        if (zVar != null) {
            yad yadVar = zVar.d;
            if (i == 0) {
                z = true;
            } else {
                z = false;
            }
            synchronized (yadVar) {
                if (yadVar.j && z) {
                    yadVar.h = SystemClock.elapsedRealtime();
                }
                yadVar.j = false;
                yadVar.i = false;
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
            tbd tbdVar = zVar.N;
            if (tbdVar == null || (((i = zVar.M) != 0 && Math.abs(tbdVar.d - i) > 1) || !tbdVar.a())) {
                zVar.K = true;
                zVar.c.g(zVar.v);
            }
        }
    }

    public final tbd d() {
        tbd tbdVar;
        z zVar = this.e;
        if (zVar == null) {
            tbdVar = null;
        } else {
            tbdVar = zVar.N;
        }
        if (tbdVar != null && (this.f == null || zVar.B)) {
            return tbdVar;
        }
        tbd tbdVar2 = this.f;
        if (tbdVar2 != null && Math.abs(tbdVar2.d - this.i) <= 1) {
            return this.f;
        }
        if (tbdVar != null) {
            return tbdVar;
        }
        return this.f;
    }

    public final boolean e() {
        tbd tbdVar;
        z zVar = this.e;
        if (zVar != null && (tbdVar = zVar.N) != null) {
            if (tbdVar.h || zVar.F) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean f() {
        z zVar;
        tbd tbdVar;
        if (this.q != this.p && (zVar = this.e) != null && (tbdVar = zVar.N) != null) {
            if (tbdVar.h || zVar.F) {
                this.q = this.p;
                if (this.d != null) {
                    ebd.b();
                    bbd g = ebd.g(this);
                    if (g != null) {
                        ebd.s(g);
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
            zf4.d("widget " + this.a + ": " + str);
        }
        pbd pbdVar = this.g;
        if (pbdVar != null) {
            pbdVar.a.h();
        }
    }

    public final void h(z zVar) {
        tbd tbdVar;
        Object[] objArr;
        bbd g;
        pbd pbdVar;
        if (zVar == this.e && (tbdVar = zVar.N) != null) {
            if (this.f == null || zVar.B) {
                this.f = null;
                this.j = tbdVar.d;
                boolean z = tbdVar.i;
                boolean z2 = false;
                if (z != this.k) {
                    objArr = 1;
                } else {
                    objArr = null;
                }
                this.k = z;
                int max = Math.max(1, tbdVar.e);
                if (max != this.h) {
                    z2 = true;
                }
                this.h = max;
                pbd pbdVar2 = this.g;
                if (pbdVar2 != null) {
                    obd obdVar = pbdVar2.a;
                    if (z2) {
                        obdVar.j();
                    }
                    obdVar.h();
                }
                if ((z2 || objArr != null) && this.d != null && (g = ebd.g(this)) != null && this.h > 0) {
                    int e = ebd.e(this.j);
                    int max2 = Math.max(50, Math.min(600, ebd.e(this.h)));
                    boolean z3 = this.k;
                    if (e > 0 && g.f == 0 && !g.k && !g.o && ebd.k(g.a()).a(e, max2, z3)) {
                        wl7 a0 = wl7.a0(g.b);
                        a0.a.b(new pj7(a0, g.c, g.d, e, max2, z3 ? 1 : 0, (byte) 2));
                    }
                    gv9 gv9Var = g.w;
                    if (gv9Var != null) {
                        gv9Var.q0("frame off screen");
                    }
                }
                if (f() && !z2 && (pbdVar = this.g) != null) {
                    obd obdVar2 = pbdVar.a;
                    obdVar2.j();
                    obdVar2.h();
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
        bm.f3(new jbd(this, (byte) 0));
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
            tbd d = d();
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
                    tbd tbdVar = zVar.O;
                    if (tbdVar != null) {
                        tbdVar.a.b();
                    }
                    zVar.O = null;
                    zVar.P = null;
                }
                long j = zVar.v;
                zVar.v = 0L;
                if (j != 0) {
                    qbd.a.execute(new d0b(zVar, j, (byte) 9));
                }
            }
            this.e = null;
            if (this.z) {
                this.z = false;
                oef oefVar = this.d;
                if (oefVar != null) {
                    oefVar.getClass();
                    ebd.F();
                }
            }
        }
    }
}
