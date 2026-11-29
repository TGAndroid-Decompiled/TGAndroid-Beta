package defpackage;

import android.content.Context;
import android.view.Surface;
import android.view.View;
import java.util.List;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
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
public final class qo6 implements uo6, ny, tu2, m17, fe, ke7, j99, af3, pz2, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, ecb {
    public final byte a;
    public final Object b;
    public final Object c;

    public qo6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final void E(mz2 mz2Var) {
        j38 j38Var = (j38) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = j38Var.Z[intValue];
        String str = mz2Var.d;
        if (intValue == 5) {
            j38Var.s = str;
        } else {
            j38Var.w = str;
        }
        editTextBoldCursor.setText(mz2Var.a);
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        np4 np4Var = (np4) this.c;
        lo6 lo6Var = (lo6) obj;
        String str = lo6Var.b;
        if ((!str.equals(np4Var.t) && !str.equals(vo6.c(np4Var))) || !lo6Var.c(context, np4Var, false) || !lo6Var.d(np4Var)) {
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
            case 2:
                p17 p17Var = (p17) obj3;
                d5c d5cVar = (d5c) obj2;
                zi8 zi8Var = (zi8) obj;
                oq5 oq5Var = d5cVar.H;
                if (!oq5Var.isEmpty()) {
                    c5c c = d5cVar.a().c();
                    xcc n = oq5Var.values().n();
                    while (n.hasNext()) {
                        a5c a5cVar = (a5c) n.next();
                        u4c u4cVar = (u4c) p17Var.d.n.get(a5cVar.a.b);
                        if (u4cVar != null && a5cVar.a.a == u4cVar.a) {
                            c.a(new a5c(u4cVar, a5cVar.b));
                        } else {
                            c.a(a5cVar);
                        }
                    }
                    d5cVar = c.b();
                }
                zi8Var.M(d5cVar);
                return;
            case 3:
                p17 p17Var2 = (p17) obj3;
                Surface surface = (Surface) obj2;
                zi8 zi8Var2 = (zi8) obj;
                ((vz6) p17Var2.a.get()).getClass();
                if (surface == null) {
                    zi8Var2.Q(null);
                    p17Var2.n = null;
                    return;
                }
                n17 n17Var = new n17(surface);
                p17Var2.n = n17Var;
                zi8Var2.Q(n17Var);
                return;
            case 4:
            case 5:
            default:
                kq kqVar = (kq) obj3;
                ((w17) obj).j(kqVar.b, (s17) kqVar.c, (hv6) obj2);
                return;
            case 6:
                uy6 uy6Var = (uy6) obj2;
                zi8 zi8Var3 = (zi8) obj;
                vz6 vz6Var = (vz6) ((p17) obj3).a.get();
                if (vz6Var != null && !vz6Var.i()) {
                    yp5 c2 = pqe.c(Boolean.TRUE);
                    rz6 rz6Var = new rz6(vz6Var, uy6Var, false);
                    c2.b(new zt4(c2, rz6Var, (byte) 0), new vf2(vz6Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final v96 apply(Object obj) {
        sy6 sy6Var = (sy6) obj;
        ((vz6) this.b).s((uy6) this.c, sy6Var);
        return pqe.c(sy6Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        uu2 uu2Var = (uu2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (uu2Var != null) {
            uu2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(ucb ucbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, wbb wbbVar, bab babVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                x88 x88Var = (x88) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = ye7.t1(x88Var.s2).k1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = ucbVar.b;
                ConnectionsManager.getInstance(x88Var.s2).sendRequest(tL_stories_editStory, new av0(x88Var, wbbVar, storyItem, ucbVar, (byte) 14));
                return;
            default:
                r88 r88Var = (r88) obj2;
                wcb wcbVar = (wcb) obj;
                x88 x88Var2 = r88Var.x;
                w88 w88Var = x88Var2.E1;
                TL_stories.StoryItem storyItem2 = w88Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    ye7.t1(x88Var2.s2).P1().r0(x88Var2.r1, x88Var2.l1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = w88Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(x88Var2.s2).sendRequest(togglegroupcallsettings, new un7(r88Var, wcbVar, (byte) 7));
                        return;
                    }
                    return;
                }
                return;
        }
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
            case 18:
                lambda$getStats$31 = ((PeerConnection) obj2).lambda$getStats$31((StatsObserver) obj, j);
                return lambda$getStats$31;
            case 20:
                lambda$addTrack$24 = ((PeerConnection) obj2).lambda$addTrack$24((List) obj, j);
                return lambda$addTrack$24;
            case 23:
                lambda$addTransceiver$28 = ((PeerConnection) obj2).lambda$addTransceiver$28((RtpTransceiver.RtpTransceiverInit) obj, j);
                return lambda$addTransceiver$28;
            case 25:
                return PeerConnectionFactory.l((AudioSource) obj2, (String) obj, j);
            default:
                return PeerConnectionFactory.h((VideoSource) obj2, (String) obj, j);
        }
    }

    @Override
    public final void g(kz8 kz8Var) {
        ((af3) this.b).g(kz8Var);
        ((af3) this.c).g(kz8Var);
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final Object k(vz6 vz6Var, uy6 uy6Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        m17 m17Var = (m17) this.b;
        switch (b) {
            case 4:
                c17 c17Var = (c17) obj;
                if (vz6Var.i()) {
                    return pqe.c(new zca(-100));
                }
                return ifc.h0((v96) m17Var.k(vz6Var, uy6Var, i), new kv2(vz6Var, uy6Var, c17Var, (byte) 16));
            default:
                k17 k17Var = (k17) obj;
                if (vz6Var.i()) {
                    return pqe.c(new zca(-100));
                }
                return ifc.h0((v96) m17Var.k(vz6Var, uy6Var, i), new kv2(vz6Var, uy6Var, k17Var, (byte) 17));
        }
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    @Override
    public final boolean u(View view) {
        return false;
    }

    @Override
    public final void v(ie ieVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((p37) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                r88 r88Var = (r88) obj2;
                wb6 wb6Var = ((lfb) obj).B0;
                if (wb6Var != null) {
                    if (!wb6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = wb6Var.f;
                        ConnectionsManager.getInstance(wb6Var.e).sendRequest(discardgroupcall, new tb6(wb6Var, (byte) 2));
                        wb6Var.h();
                        return;
                    }
                    return;
                }
                r88Var.x.u0();
                return;
            case 12:
                j38 j38Var = (j38) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!j38Var.w0) {
                    j38Var.t1.clear();
                }
                j38Var.u1.clear();
                r28 r28Var = j38Var.C1;
                r28Var.d.c1(j38Var.F, j38Var.G, j38Var.H, zArr[0], null, null, r28Var.b);
                j38Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((j38) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(nd6.M0(2131747189, null));
                return;
            case 15:
                ((j38) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.P0();
                return;
        }
    }

    public qo6(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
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
            case 17:
                lambda$removeTrack$27 = peerConnection.lambda$removeTrack$27((RtpSender) obj);
                return lambda$removeTrack$27;
            case 18:
            case 20:
            default:
                lambda$addIceCandidate$13 = peerConnection.lambda$addIceCandidate$13((IceCandidate) obj);
                return lambda$addIceCandidate$13;
            case 19:
                lambda$setConfiguration$12 = peerConnection.lambda$setConfiguration$12((PeerConnection.RTCConfiguration) obj);
                return lambda$setConfiguration$12;
            case 21:
                lambda$removeIceCandidates$15 = peerConnection.lambda$removeIceCandidates$15((IceCandidate[]) obj);
                return lambda$removeIceCandidates$15;
        }
    }

    @Override
    public final void r(View view, float f, float f2) {
    }
}
