package defpackage;

import android.content.Context;
import android.media.AudioManager;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_phone_checkGroupCall;
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.tlgen.TLMethod_phone_joinGroupCall;
import org.telegram.tlgen.TLMethod_phone_leaveGroupCall;
public abstract class eh6 implements tw7 {
    public static eh6 N;
    public int E;
    public volatile boolean F;
    public volatile boolean G;
    public boolean I;
    public Runnable J;
    public Runnable K;
    public ArrayList L;
    public ArrayList M;
    public final TL_stories.StoryItem a;
    public final long b;
    public final int c;
    public final Context d;
    public final int e;
    public final TLRPC.InputGroupCall f;
    public final boolean h;
    public boolean n;
    public TLRPC.GroupCall s;
    public boolean x;
    public TLRPC.GroupCallParticipant y;
    public boolean r = false;
    public boolean w = false;
    public float H = 1.0f;

    public eh6(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = inputGroupCall;
        this.a = storyItem;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        zf4.b("[LivePlayer] setup to call " + inputGroupCall.id);
        xw7.f(i).a(this, xw7.y2);
    }

    public static eh6 g(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        eh6 x0aVar;
        if (z && !z2) {
            x0aVar = new eh6(context, i, storyItem, j, i2, true, inputGroupCall, false);
            e1a.Z.add(x0aVar);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else {
            x0aVar = new x0a(context, i, storyItem, j, i2, z, inputGroupCall, z2, z3);
        }
        x0aVar.n();
        return x0aVar;
    }

    public final void A() {
        this.J = null;
        if (this.w) {
            return;
        }
        z(a.o());
        TLMethod_phone_checkGroupCall tLMethod_phone_checkGroupCall = new TLMethod_phone_checkGroupCall();
        tLMethod_phone_checkGroupCall.call = this.f;
        int i = this.E;
        tLMethod_phone_checkGroupCall.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_checkGroupCall, new dh6(this, i, (byte) 0));
    }

    public final void B() {
        this.K = null;
        if (this.w) {
            return;
        }
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_getGroupCall, new bh6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (!this.w && this.r != z) {
            if (this.n && z) {
                return;
            }
            this.r = z;
            xw7.f(this.e).k(xw7.H2, Long.valueOf(j()));
        }
    }

    public final void E(boolean z) {
        int i;
        if (this.w) {
            z = false;
        }
        if (this.I != z) {
            this.I = z;
            Runnable runnable = this.J;
            if (!z) {
                if (runnable != null) {
                    bm.r(runnable);
                    this.J = null;
                }
                Runnable runnable2 = this.K;
                if (runnable2 != null) {
                    bm.r(runnable2);
                    this.K = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                bm.r(runnable);
            }
            ch6 ch6Var = new ch6(this, (byte) 1);
            this.J = ch6Var;
            bm.h3(ch6Var, 4000L);
            Runnable runnable3 = this.K;
            if (runnable3 != null) {
                bm.r(runnable3);
            }
            ch6 ch6Var2 = new ch6(this, (byte) 2);
            this.K = ch6Var2;
            if (o()) {
                i = 5000;
            } else {
                i = 20000;
            }
            bm.h3(ch6Var2, i);
        }
    }

    public final void F(float f) {
        zo8 zo8Var;
        float l = Utilities.l(f);
        ih6 ih6Var = ih6.E;
        if (ih6Var != null && ih6Var.b == this && (zo8Var = ih6Var.a) != null && zo8Var.f() && ih6Var.a.c != 0) {
            ih6 ih6Var2 = ih6.E;
            l = (ih6Var2 == null || !ih6Var2.y) ? 1.0f : 0.0f;
        }
        zf4.b("setVolume(" + l + ")");
        if (Math.abs(l - this.H) >= 0.01f) {
            this.H = l;
            if (this.w) {
                return;
            }
            a();
        }
    }

    public final void G() {
        TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
        int i = this.e;
        tL_updateStory.peer = pk7.u1(i).A1(this.b);
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        tL_updateStory.story = tL_storyItemDeleted;
        tL_storyItemDeleted.id = this.c;
        pk7.u1(i).Q1().b0(tL_updateStory);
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
        if (i == xw7.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.GroupCall groupCall = (TLRPC.GroupCall) objArr[1];
            if (this.b == longValue) {
                c6c.a(this.s, groupCall);
                this.s = groupCall;
                xw7.f(this.e).k(xw7.H2, Long.valueOf(groupCall.id));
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
            xw7.f(i).n(this, xw7.y2);
            zf4.b("[LivePlayer] destroyed");
            if (this.x) {
                TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall = new TLMethod_phone_leaveGroupCall();
                tLMethod_phone_leaveGroupCall.call = this.f;
                tLMethod_phone_leaveGroupCall.source = this.E;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_leaveGroupCall, new bh6(this, (byte) 3));
            }
            t();
            if (N == this) {
                N = null;
                xw7.f(i).k(xw7.H2, Long.valueOf(j()));
            }
        }
    }

    public final boolean i(TLRPC.InputGroupCall inputGroupCall) {
        TLRPC.InputGroupCall inputGroupCall2 = this.f;
        if (inputGroupCall2 != inputGroupCall && inputGroupCall2.id != inputGroupCall.id) {
            return false;
        }
        return true;
    }

    public final long j() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall != null) {
            return groupCall.id;
        }
        TLRPC.InputGroupCall inputGroupCall = this.f;
        if (inputGroupCall != null) {
            return inputGroupCall.id;
        }
        return 0L;
    }

    public final int k() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null || (groupCall.flags & 16) == 0) {
            return Integer.MAX_VALUE;
        }
        return groupCall.stream_dc_id;
    }

    public final TLRPC.Peer l() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null) {
            return null;
        }
        return groupCall.default_send_as;
    }

    public final long m() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall == null) {
            return 0L;
        }
        return groupCall.send_paid_messages_stars;
    }

    public void n() {
        if (this.w) {
            return;
        }
        int nextInt = (Utilities.b.nextInt() & Integer.MAX_VALUE) | 1;
        s(nextInt, "{\"fingerprints\": [], \"ufrag\": \"\", \"pwd\": \"\", \"ssrc\": " + nextInt + ", \"ssrc-groups\": []}");
    }

    public final boolean o() {
        TLRPC.GroupCall groupCall = this.s;
        if (groupCall != null && groupCall.creator) {
            return true;
        }
        long j = this.b;
        int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
        int i2 = this.e;
        if (i >= 0) {
            if (znc.h(i2).e() == j) {
                return true;
            }
            return false;
        }
        return bf2.w(14, pk7.u1(i2).M0(Long.valueOf(-j)));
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
        this.E = i;
        this.F = true;
        TLMethod_phone_joinGroupCall tLMethod_phone_joinGroupCall = new TLMethod_phone_joinGroupCall();
        boolean z = !this.n;
        tLMethod_phone_joinGroupCall.muted = z;
        tLMethod_phone_joinGroupCall.video_stopped = z;
        tLMethod_phone_joinGroupCall.call = this.f;
        TLRPC.TL_dataJSON tL_dataJSON = new TLRPC.TL_dataJSON();
        tLMethod_phone_joinGroupCall.params = tL_dataJSON;
        tL_dataJSON.data = str;
        TLRPC.TL_inputPeerUser tL_inputPeerUser = new TLRPC.TL_inputPeerUser();
        tLMethod_phone_joinGroupCall.join_as = tL_inputPeerUser;
        tL_inputPeerUser.user_id = znc.h(k5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_joinGroupCall, new dh6(this, i, (byte) 1));
    }

    public abstract void t();

    public abstract void x();

    public abstract void y(TLRPC.TL_dataJSON tL_dataJSON, boolean z);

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
