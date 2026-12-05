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
public final class cr6 implements gr6, zx, kv2, x37, nd, wg7, id9, qf3, g03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, ogb {
    public final byte a;
    public final Object b;
    public final Object c;

    public cr6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final void F(d03 d03Var) {
        k78 k78Var = (k78) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = k78Var.Z[intValue];
        String str = d03Var.d;
        if (intValue == 5) {
            k78Var.s = str;
        } else {
            k78Var.w = str;
        }
        editTextBoldCursor.setText(d03Var.a);
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        mr4 mr4Var = (mr4) this.c;
        yq6 yq6Var = (yq6) obj;
        String str = yq6Var.b;
        if ((!str.equals(mr4Var.t) && !str.equals(hr6.c(mr4Var))) || !yq6Var.c(context, mr4Var, false) || !yq6Var.d(mr4Var)) {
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
                a47 a47Var = (a47) obj3;
                o9c o9cVar = (o9c) obj2;
                bn8 bn8Var = (bn8) obj;
                vs5 vs5Var = o9cVar.H;
                if (!vs5Var.isEmpty()) {
                    n9c c = o9cVar.a().c();
                    khc n = vs5Var.values().n();
                    while (n.hasNext()) {
                        l9c l9cVar = (l9c) n.next();
                        f9c f9cVar = (f9c) a47Var.d.n.get(l9cVar.a.b);
                        if (f9cVar != null && l9cVar.a.a == f9cVar.a) {
                            c.a(new l9c(f9cVar, l9cVar.b));
                        } else {
                            c.a(l9cVar);
                        }
                    }
                    o9cVar = c.b();
                }
                bn8Var.M(o9cVar);
                return;
            case 3:
                a47 a47Var2 = (a47) obj3;
                Surface surface = (Surface) obj2;
                bn8 bn8Var2 = (bn8) obj;
                ((g27) a47Var2.a.get()).getClass();
                if (surface == null) {
                    bn8Var2.Q(null);
                    a47Var2.n = null;
                    return;
                }
                y37 y37Var = new y37(surface);
                a47Var2.n = y37Var;
                bn8Var2.Q(y37Var);
                return;
            case 4:
            case 5:
            default:
                xp xpVar = (xp) obj3;
                ((h47) obj).j(xpVar.b, (d47) xpVar.c, (rx6) obj2);
                return;
            case 6:
                f17 f17Var = (f17) obj2;
                bn8 bn8Var3 = (bn8) obj;
                g27 g27Var = (g27) ((a47) obj3).a.get();
                if (g27Var != null && !g27Var.i()) {
                    fs5 c2 = tve.c(Boolean.TRUE);
                    c27 c27Var = new c27(g27Var, f17Var, false);
                    c2.b(new yv4(c2, c27Var, (byte) 0), new fg2(g27Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final gc6 apply(Object obj) {
        d17 d17Var = (d17) obj;
        ((g27) this.b).s((f17) this.c, d17Var);
        return tve.c(d17Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        lv2 lv2Var = (lv2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (lv2Var != null) {
            lv2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(dhb dhbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, xdb xdbVar, icb icbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                wc8 wc8Var = (wc8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = kh7.s1(wc8Var.w2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = dhbVar.b;
                ConnectionsManager.getInstance(wc8Var.w2).sendRequest(tL_stories_editStory, new zu0(wc8Var, xdbVar, storyItem, dhbVar, (byte) 15));
                return;
            default:
                rc8 rc8Var = (rc8) obj2;
                fhb fhbVar = (fhb) obj;
                wc8 wc8Var2 = rc8Var.x;
                vc8 vc8Var = wc8Var2.I1;
                TL_stories.StoryItem storyItem2 = vc8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    kh7.s1(wc8Var2.w2).O1().r0(wc8Var2.v1, wc8Var2.p1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = vc8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(wc8Var2.w2).sendRequest(togglegroupcallsettings, new cq7(rc8Var, fhbVar, (byte) 7));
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
    public final boolean e0(View view) {
        return false;
    }

    @Override
    public final void f(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void h(m39 m39Var) {
        ((qf3) this.b).h(m39Var);
        ((qf3) this.c).h(m39Var);
    }

    @Override
    public final Object l(g27 g27Var, f17 f17Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        x37 x37Var = (x37) this.b;
        switch (b) {
            case 4:
                m37 m37Var = (m37) obj;
                if (g27Var.i()) {
                    return tve.c(new aha(-100));
                }
                return wjc.h0((gc6) x37Var.l(g27Var, f17Var, i), new bw2(g27Var, f17Var, m37Var, (byte) 16));
            default:
                v37 v37Var = (v37) obj;
                if (g27Var.i()) {
                    return tve.c(new aha(-100));
                }
                return wjc.h0((gc6) x37Var.l(g27Var, f17Var, i), new bw2(g27Var, f17Var, v37Var, (byte) 17));
        }
    }

    @Override
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 8:
                ((boolean[]) obj)[0] = true;
                ((a67) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                rc8 rc8Var = (rc8) obj2;
                ie6 ie6Var = ((ujb) obj).B0;
                if (ie6Var != null) {
                    if (!ie6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = ie6Var.f;
                        ConnectionsManager.getInstance(ie6Var.e).sendRequest(discardgroupcall, new fe6(ie6Var, (byte) 2));
                        ie6Var.h();
                        return;
                    }
                    return;
                }
                rc8Var.x.w0();
                return;
            case 12:
                k78 k78Var = (k78) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!k78Var.w0) {
                    k78Var.t1.clear();
                }
                k78Var.u1.clear();
                s68 s68Var = k78Var.C1;
                s68Var.d.c1(k78Var.F, k78Var.G, k78Var.H, zArr[0], null, null, s68Var.b);
                k78Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((k78) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(ag6.M0(2131747168, null));
                return;
            case 15:
                ((k78) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
                return;
            case 16:
                p pVar = (p) obj2;
                pVar.c0 = true;
                pVar.b0.email_unconfirmed_pattern = (String) obj;
                pVar.P0();
                return;
        }
    }

    @Override
    public final void run() {
        ((PeerConnection) this.b).lambda$setLocalDescription$6((SdpObserver) this.c);
    }

    public cr6(Object obj, Object obj2, byte b) {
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
    public final void H(View view, float f, float f2) {
    }
}
