package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.p;
import org.webrtc.AudioSource;
import org.webrtc.IceCandidate;
import org.webrtc.NativeLifecycleLock;
import org.webrtc.PeerConnection;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;
import org.webrtc.SdpObserver;
import org.webrtc.StatsObserver;
import org.webrtc.VideoSource;
public final class jt6 implements u1c, qt6, ky, ew2, w57, vd, zi7, vf9, mg3, a13, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, ljb {
    public final byte a;
    public final Object b;
    public final Object c;

    public jt6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        is4 is4Var = (is4) this.c;
        it6 it6Var = (it6) obj;
        String str = it6Var.b;
        if ((!str.equals(is4Var.t) && !str.equals(rt6.c(is4Var))) || !it6Var.c(context, is4Var, false) || !it6Var.d(is4Var)) {
            return 0;
        }
        return 1;
    }

    @Override
    public final void accept(Object obj) {
        byte b = this.a;
        Object obj2 = this.c;
        Object obj3 = this.b;
        switch (b) {
            case 3:
                z57 z57Var = (z57) obj3;
                mcc mccVar = (mcc) obj2;
                lp8 lp8Var = (lp8) obj;
                fv5 fv5Var = mccVar.H;
                if (!fv5Var.isEmpty()) {
                    lcc c = mccVar.a().c();
                    fkc n = fv5Var.values().n();
                    while (n.hasNext()) {
                        jcc jccVar = (jcc) n.next();
                        dcc dccVar = (dcc) z57Var.d.n.get(jccVar.a.b);
                        if (dccVar != null && jccVar.a.a == dccVar.a) {
                            c.a(new jcc(dccVar, jccVar.b));
                        } else {
                            c.a(jccVar);
                        }
                    }
                    mccVar = c.b();
                }
                lp8Var.M(mccVar);
                return;
            case 4:
                z57 z57Var2 = (z57) obj3;
                Surface surface = (Surface) obj2;
                lp8 lp8Var2 = (lp8) obj;
                ((g47) z57Var2.a.get()).getClass();
                if (surface == null) {
                    lp8Var2.Q(null);
                    z57Var2.n = null;
                    return;
                }
                x57 x57Var = new x57(surface);
                z57Var2.n = x57Var;
                lp8Var2.Q(x57Var);
                return;
            case 5:
            case 6:
            default:
                kq kqVar = (kq) obj3;
                ((g67) obj).i(kqVar.b, (c67) kqVar.c, (rz6) obj2);
                return;
            case 7:
                d37 d37Var = (d37) obj2;
                lp8 lp8Var3 = (lp8) obj;
                g47 g47Var = (g47) ((z57) obj3).a.get();
                if (g47Var != null && !g47Var.i()) {
                    pu5 c2 = rye.c(Boolean.TRUE);
                    c47 c47Var = new c47(g47Var, d37Var, false);
                    c2.b(new yw4(c2, c47Var, (byte) 0), new wg2(g47Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final qe6 apply(Object obj) {
        b37 b37Var = (b37) obj;
        ((g47) this.b).s((d37) this.c, b37Var);
        return rye.c(b37Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        fw2 fw2Var = (fw2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (fw2Var != null) {
            fw2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(bkb bkbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, veb vebVar, g8b g8bVar) {
        hf8 hf8Var = (hf8) this.b;
        TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.c;
        TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
        tL_stories_editStory.peer = oj7.s1(hf8Var.d2).j1(storyItem.dialogId);
        tL_stories_editStory.id = storyItem.id;
        tL_stories_editStory.flags |= 4;
        tL_stories_editStory.privacy_rules = bkbVar.b;
        ConnectionsManager.getInstance(hf8Var.d2).sendRequest(tL_stories_editStory, new jv0(hf8Var, vebVar, storyItem, bkbVar, (byte) 15));
    }

    @Override
    public final Object call(long j) {
        Boolean lambda$getStats$31;
        RtpSender lambda$addTrack$24;
        RtpTransceiver lambda$addTransceiver$28;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 20:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 22:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 25:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 27:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void d(d69 d69Var) {
        ((mg3) this.b).d(d69Var);
        ((mg3) this.c).d(d69Var);
    }

    @Override
    public final void g(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.b).l0((Context) this.c, view, i, f, f2);
    }

    @Override
    public final Object k(g47 g47Var, d37 d37Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        w57 w57Var = (w57) this.b;
        switch (b) {
            case 5:
                l57 l57Var = (l57) obj;
                if (g47Var.i()) {
                    return rye.c(new pja(-100));
                }
                return smc.h0((qe6) w57Var.k(g47Var, d37Var, i), new ww2(g47Var, d37Var, l57Var, (byte) 16));
            default:
                u57 u57Var = (u57) obj;
                if (g47Var.i()) {
                    return rye.c(new pja(-100));
                }
                return smc.h0((qe6) w57Var.k(g47Var, d37Var, i), new ww2(g47Var, d37Var, u57Var, (byte) 17));
        }
    }

    @Override
    public final void m(x03 x03Var) {
        u98 u98Var = (u98) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = u98Var.Z[intValue];
        String str = x03Var.d;
        if (intValue == 5) {
            u98Var.s = str;
        } else {
            u98Var.w = str;
        }
        editTextBoldCursor.setText(x03Var.a);
    }

    @Override
    public final void o(de deVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 9:
                ((boolean[]) obj)[0] = true;
                ((z77) obj2).Q();
                return;
            case 10:
            case 11:
            case 13:
            case 16:
            default:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.Q0();
                return;
            case 12:
                ((p18) obj2).a((TL_stars.TL_starGiftUnique) obj);
                return;
            case 14:
                u98 u98Var = (u98) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!u98Var.w0) {
                    u98Var.t1.clear();
                }
                u98Var.u1.clear();
                a98 a98Var = u98Var.C1;
                a98Var.d.d1(u98Var.F, u98Var.G, u98Var.H, zArr[0], null, null, a98Var.b);
                u98Var.finishFragment();
                return;
            case 15:
                int[] iArr = ((u98) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(ki6.M0(2131747136, null));
                return;
            case 17:
                ((u98) obj2).v1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
        }
    }

    @Override
    public final void run() {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                mt6 mt6Var = (mt6) obj2;
                mt6Var.T.set(mt6Var.A((rq4) obj, mt6Var.N, 0));
                return;
            default:
                ((PeerConnection) obj2).lambda$setLocalDescription$6((SdpObserver) obj);
                return;
        }
    }

    @Override
    public final boolean z(View view) {
        return false;
    }

    @Override
    public final Object call() {
        Boolean lambda$removeTrack$27;
        Boolean lambda$setConfiguration$12;
        Boolean lambda$removeIceCandidates$15;
        Boolean lambda$addIceCandidate$13;
        byte b = this.a;
        Object obj = this.c;
        PeerConnection peerConnection = (PeerConnection) this.b;
        switch (b) {
            case 19:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 20:
            case 22:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 21:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 23:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void l(View view, float f, float f2) {
    }
}
