package defpackage;

import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
public abstract class id6 implements ss7 {
    public static id6 Q;
    public int H;
    public volatile boolean I;
    public volatile boolean J;
    public boolean L;
    public Runnable M;
    public Runnable N;
    public ArrayList O;
    public ArrayList P;
    public final e0d a;
    public final long b;
    public final int c;
    public final Context d;
    public final int e;
    public final c2c f;
    public final boolean h;
    public boolean n;
    public tyb s;
    public boolean x;
    public xyb y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public id6(Context context, int i, e0d e0dVar, long j, int i2, boolean z, c2c c2cVar, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = c2cVar;
        this.a = e0dVar;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        qe4.b("[LivePlayer] setup to call " + c2cVar.id);
        ws7.f(i).a(this, ws7.y2);
    }

    public static id6 g(Context context, int i, e0d e0dVar, long j, int i2, boolean z, c2c c2cVar, boolean z2, boolean z3) {
        id6 iu9Var;
        if (z && !z2) {
            iu9Var = new id6(context, i, e0dVar, j, i2, true, c2cVar, false);
            ou9.c0.add(iu9Var);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else {
            iu9Var = new iu9(context, i, e0dVar, j, i2, z, c2cVar, z2, z3);
        }
        iu9Var.n();
        return iu9Var;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        jje jjeVar = new jje();
        jjeVar.call = this.f;
        int i = this.H;
        jjeVar.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(jjeVar, new hd6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new fd6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (!this.w && this.r != z) {
            if (this.n && z) {
                return;
            }
            this.r = z;
            ws7.f(this.e).k(ws7.H2, Long.valueOf(j()));
        }
    }

    public final void E(boolean z) {
        int i;
        if (this.w) {
            z = false;
        }
        if (this.L != z) {
            this.L = z;
            Runnable runnable = this.M;
            if (!z) {
                if (runnable != null) {
                    pm.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    pm.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                pm.r(runnable);
            }
            gd6 gd6Var = new gd6(this, (byte) 1);
            this.M = gd6Var;
            pm.i3(gd6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                pm.r(runnable3);
            }
            gd6 gd6Var2 = new gd6(this, (byte) 2);
            this.N = gd6Var2;
            if (o()) {
                i = 5000;
            } else {
                i = 20000;
            }
            pm.i3(gd6Var2, i);
        }
    }

    public final void F(float f) {
        vj8 vj8Var;
        float l = Utilities.l(f);
        md6 md6Var = md6.H;
        if (md6Var != null && md6Var.b == this && (vj8Var = md6Var.a) != null && vj8Var.f() && md6Var.a.c != 0) {
            md6 md6Var2 = md6.H;
            l = (md6Var2 == null || !md6Var2.y) ? 1.0f : 0.0f;
        }
        qe4.b("setVolume(" + l + ")");
        if (Math.abs(l - this.K) >= 0.01f) {
            this.K = l;
            if (this.w) {
                return;
            }
            a();
        }
    }

    public final void G() {
        ?? tLObject = new TLObject();
        int i = this.e;
        tLObject.peer = gg7.w1(i).C1(this.b);
        e0d e0dVar = new e0d();
        tLObject.story = e0dVar;
        e0dVar.id = this.c;
        gg7.w1(i).S1().b0(tLObject);
        h();
    }

    public abstract void a();

    public boolean b() {
        return false;
    }

    public boolean c() {
        return true;
    }

    public abstract void d();

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == ws7.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            tyb tybVar = (tyb) objArr[1];
            if (this.b == longValue) {
                d0f.a(this.s, tybVar);
                this.s = tybVar;
                ws7.f(this.e).k(ws7.H2, Long.valueOf(tybVar.id));
            }
        }
    }

    public final boolean e() {
        if (this.s == null || o()) {
            return false;
        }
        return !this.s.messages_enabled;
    }

    public final void h() {
        if (!this.w) {
            this.w = true;
            E(false);
            int i = this.e;
            ws7.f(i).n(this, ws7.y2);
            qe4.b("[LivePlayer] destroyed");
            if (this.x) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.f;
                tLMethod.source = this.H;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new fd6(this, (byte) 3));
            }
            t();
            if (Q == this) {
                Q = null;
                ws7.f(i).k(ws7.H2, Long.valueOf(j()));
            }
        }
    }

    public final boolean i(c2c c2cVar) {
        c2c c2cVar2 = this.f;
        if (c2cVar2 != c2cVar && c2cVar2.id != c2cVar.id) {
            return false;
        }
        return true;
    }

    public final long j() {
        tyb tybVar = this.s;
        if (tybVar != null) {
            return tybVar.id;
        }
        c2c c2cVar = this.f;
        if (c2cVar != null) {
            return c2cVar.id;
        }
        return 0L;
    }

    public final int k() {
        tyb tybVar = this.s;
        if (tybVar == null || (tybVar.flags & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return tybVar.stream_dc_id;
    }

    public final bnc l() {
        tyb tybVar = this.s;
        if (tybVar == null) {
            return null;
        }
        return tybVar.default_send_as;
    }

    public final long m() {
        tyb tybVar = this.s;
        if (tybVar == null) {
            return 0L;
        }
        return tybVar.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & Integer.MAX_VALUE) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        tyb tybVar = this.s;
        if (tybVar != null && tybVar.creator) {
            return true;
        }
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.e;
        if (i >= 0) {
            if (zhf.h(i2).e() == j) {
                return true;
            }
            return false;
        }
        return gd2.w(14, gg7.w1(i2).O0(Long.valueOf(-j)));
    }

    public final boolean p() {
        if (!this.w && this.r) {
            return true;
        }
        return false;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public final void s(int i, String str) {
        this.H = i;
        this.I = true;
        ?? tLMethod = new TLMethod();
        boolean z = !this.n;
        tLMethod.muted = z;
        tLMethod.video_stopped = z;
        tLMethod.call = this.f;
        ?? tLObject = new TLObject();
        tLMethod.params = tLObject;
        tLObject.data = str;
        ?? tLObject2 = new TLObject();
        tLMethod.join_as = tLObject2;
        tLObject2.user_id = zhf.h(l5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new hd6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(nub nubVar, boolean z);

    public abstract void z(boolean z);

    public void H() {
    }

    public void f() {
    }

    public void u() {
    }

    public void v() {
    }

    public void D(boolean z) {
    }

    public void w(jxb jxbVar) {
    }
}
