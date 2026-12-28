package defpackage;

import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
public abstract class sg6 implements uv7 {
    public static sg6 Q;
    public int H;
    public volatile boolean I;
    public volatile boolean J;
    public boolean L;
    public Runnable M;
    public Runnable N;
    public ArrayList O;
    public ArrayList P;
    public final TL_stories.StoryItem a;
    public final long b;
    public final int c;
    public final Context d;
    public final int e;
    public final h4c f;
    public final boolean h;
    public boolean n;
    public a1c s;
    public boolean x;
    public d1c y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public sg6(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, h4c h4cVar, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = h4cVar;
        this.a = storyItem;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        tg4.b("[LivePlayer] setup to call " + h4cVar.id);
        yv7.f(i).a(this, yv7.y2);
    }

    public static sg6 g(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, h4c h4cVar, boolean z2, boolean z3) {
        sg6 ny9Var;
        if (z && !z2) {
            ny9Var = new sg6(context, i, storyItem, j, i2, true, h4cVar, false);
            ty9.c0.add(ny9Var);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else {
            ny9Var = new ny9(context, i, storyItem, j, i2, z, h4cVar, z2, z3);
        }
        ny9Var.n();
        return ny9Var;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        l7e l7eVar = new l7e();
        l7eVar.call = this.f;
        int i = this.H;
        l7eVar.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(l7eVar, new rg6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new pg6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (!this.w && this.r != z) {
            if (this.n && z) {
                return;
            }
            this.r = z;
            yv7.f(this.e).k(yv7.H2, Long.valueOf(j()));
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
                    nm.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    nm.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                nm.r(runnable);
            }
            qg6 qg6Var = new qg6(this, (byte) 1);
            this.M = qg6Var;
            nm.i3(qg6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                nm.r(runnable3);
            }
            qg6 qg6Var2 = new qg6(this, (byte) 2);
            this.N = qg6Var2;
            if (o()) {
                i = 5000;
            } else {
                i = 20000;
            }
            nm.i3(qg6Var2, i);
        }
    }

    public final void F(float f) {
        xm8 xm8Var;
        float l = Utilities.l(f);
        wg6 wg6Var = wg6.H;
        if (wg6Var != null && wg6Var.b == this && (xm8Var = wg6Var.a) != null && xm8Var.f() && wg6Var.a.c != 0) {
            wg6 wg6Var2 = wg6.H;
            l = (wg6Var2 == null || !wg6Var2.y) ? 1.0f : 0.0f;
        }
        tg4.b("setVolume(" + l + ")");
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
        tLObject.peer = gj7.w1(i).C1(this.b);
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        tLObject.story = tL_storyItemDeleted;
        tL_storyItemDeleted.id = this.c;
        gj7.w1(i).S1().b0(tLObject);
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
        if (i == yv7.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            a1c a1cVar = (a1c) objArr[1];
            if (this.b == longValue) {
                goe.a(this.s, a1cVar);
                this.s = a1cVar;
                yv7.f(this.e).k(yv7.H2, Long.valueOf(a1cVar.id));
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
            yv7.f(i).n(this, yv7.y2);
            tg4.b("[LivePlayer] destroyed");
            if (this.x) {
                ?? tLMethod = new TLMethod();
                tLMethod.call = this.f;
                tLMethod.source = this.H;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod, new pg6(this, (byte) 3));
            }
            t();
            if (Q == this) {
                Q = null;
                yv7.f(i).k(yv7.H2, Long.valueOf(j()));
            }
        }
    }

    public final boolean i(h4c h4cVar) {
        h4c h4cVar2 = this.f;
        if (h4cVar2 != h4cVar && h4cVar2.id != h4cVar.id) {
            return false;
        }
        return true;
    }

    public final long j() {
        a1c a1cVar = this.s;
        if (a1cVar != null) {
            return a1cVar.id;
        }
        h4c h4cVar = this.f;
        if (h4cVar != null) {
            return h4cVar.id;
        }
        return 0L;
    }

    public final int k() {
        a1c a1cVar = this.s;
        if (a1cVar == null || (a1cVar.flags & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return a1cVar.stream_dc_id;
    }

    public final cic l() {
        a1c a1cVar = this.s;
        if (a1cVar == null) {
            return null;
        }
        return a1cVar.default_send_as;
    }

    public final long m() {
        a1c a1cVar = this.s;
        if (a1cVar == null) {
            return 0L;
        }
        return a1cVar.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & Integer.MAX_VALUE) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        a1c a1cVar = this.s;
        if (a1cVar != null && a1cVar.creator) {
            return true;
        }
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.e;
        if (i >= 0) {
            if (b6f.h(i2).e() == j) {
                return true;
            }
            return false;
        }
        return pe2.w(14, gj7.w1(i2).O0(Long.valueOf(-j)));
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
        tLObject2.user_id = b6f.h(j5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod, new rg6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(vxb vxbVar, boolean z);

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

    public void w(TLRPC.TL_error tL_error) {
    }
}
