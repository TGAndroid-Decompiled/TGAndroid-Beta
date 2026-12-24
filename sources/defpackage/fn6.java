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
public abstract class fn6 implements f38 {
    public static fn6 Q;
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
    public final TLRPC.InputGroupCall f;
    public final boolean h;
    public boolean n;
    public TLRPC.GroupCall s;
    public boolean x;
    public TLRPC.GroupCallParticipant y;
    public boolean r = false;
    public boolean w = false;
    public float K = 1.0f;

    public fn6(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2) {
        this.d = context;
        this.e = i;
        this.f = inputGroupCall;
        this.a = storyItem;
        this.b = j;
        this.c = i2;
        this.h = z;
        this.n = z2;
        tk4.b("[LivePlayer] setup to call " + inputGroupCall.id);
        j38.f(i).a(this, j38.y2);
    }

    public static fn6 g(Context context, int i, TL_stories.StoryItem storyItem, long j, int i2, boolean z, TLRPC.InputGroupCall inputGroupCall, boolean z2, boolean z3) {
        fn6 e8aVar;
        if (z && !z2) {
            e8aVar = new fn6(context, i, storyItem, j, i2, true, inputGroupCall, false);
            l8a.c0.add(e8aVar);
            AudioManager audioManager = (AudioManager) context.getSystemService("audio");
            audioManager.setMode(0);
            audioManager.setBluetoothScoOn(false);
        } else {
            e8aVar = new e8a(context, i, storyItem, j, i2, z, inputGroupCall, z2, z3);
        }
        e8aVar.n();
        return e8aVar;
    }

    public final void A() {
        this.M = null;
        if (this.w) {
            return;
        }
        z(a.o());
        TLMethod_phone_checkGroupCall tLMethod_phone_checkGroupCall = new TLMethod_phone_checkGroupCall();
        tLMethod_phone_checkGroupCall.call = this.f;
        int i = this.H;
        tLMethod_phone_checkGroupCall.sources.add(Integer.valueOf(i));
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_checkGroupCall, new en6(this, i, (byte) 0));
    }

    public final void B() {
        this.N = null;
        if (this.w) {
            return;
        }
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = this.f;
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_getGroupCall, new cn6(this, (byte) 1));
    }

    public final void C(boolean z) {
        if (!this.w && this.r != z) {
            if (this.n && z) {
                return;
            }
            this.r = z;
            j38.f(this.e).k(j38.H2, Long.valueOf(j()));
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
                    cn.r(runnable);
                    this.M = null;
                }
                Runnable runnable2 = this.N;
                if (runnable2 != null) {
                    cn.r(runnable2);
                    this.N = null;
                    return;
                }
                return;
            }
            if (runnable != null) {
                cn.r(runnable);
            }
            dn6 dn6Var = new dn6(this, (byte) 1);
            this.M = dn6Var;
            cn.h3(dn6Var, 4000L);
            Runnable runnable3 = this.N;
            if (runnable3 != null) {
                cn.r(runnable3);
            }
            dn6 dn6Var2 = new dn6(this, (byte) 2);
            this.N = dn6Var2;
            if (o()) {
                i = 5000;
            } else {
                i = 20000;
            }
            cn.h3(dn6Var2, i);
        }
    }

    public final void F(float f) {
        lv8 lv8Var;
        float l = Utilities.l(f);
        jn6 jn6Var = jn6.H;
        if (jn6Var != null && jn6Var.b == this && (lv8Var = jn6Var.a) != null && lv8Var.f() && jn6Var.a.c != 0) {
            jn6 jn6Var2 = jn6.H;
            l = (jn6Var2 == null || !jn6Var2.y) ? 1.0f : 0.0f;
        }
        tk4.b("setVolume(" + l + ")");
        if (Math.abs(l - this.K) >= 0.01f) {
            this.K = l;
            if (this.w) {
                return;
            }
            a();
        }
    }

    public final void G() {
        TL_stories.TL_updateStory tL_updateStory = new TL_stories.TL_updateStory();
        int i = this.e;
        tL_updateStory.peer = pq7.v1(i).B1(this.b);
        TL_stories.TL_storyItemDeleted tL_storyItemDeleted = new TL_stories.TL_storyItemDeleted();
        tL_updateStory.story = tL_storyItemDeleted;
        tL_storyItemDeleted.id = this.c;
        pq7.v1(i).R1().b0(tL_updateStory);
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
        if (i == j38.y2) {
            long longValue = ((Long) objArr[0]).longValue();
            TLRPC.GroupCall groupCall = (TLRPC.GroupCall) objArr[1];
            if (this.b == longValue) {
                aec.a(this.s, groupCall);
                this.s = groupCall;
                j38.f(this.e).k(j38.H2, Long.valueOf(groupCall.id));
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
            j38.f(i).n(this, j38.y2);
            tk4.b("[LivePlayer] destroyed");
            if (this.x) {
                TLMethod_phone_leaveGroupCall tLMethod_phone_leaveGroupCall = new TLMethod_phone_leaveGroupCall();
                tLMethod_phone_leaveGroupCall.call = this.f;
                tLMethod_phone_leaveGroupCall.source = this.H;
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_leaveGroupCall, new cn6(this, (byte) 3));
            }
            t();
            if (Q == this) {
                Q = null;
                j38.f(i).k(j38.H2, Long.valueOf(j()));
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
            if (hwc.h(i2).e() == j) {
                return true;
            }
            return false;
        }
        return hh2.w(14, pq7.v1(i2).N0(Long.valueOf(-j)));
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
        tL_inputPeerUser.user_id = hwc.h(k5.a(this.e).a).e();
        ConnectionsManager.getInstance(this.e).sendRequest(tLMethod_phone_joinGroupCall, new en6(this, i, (byte) 1));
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
