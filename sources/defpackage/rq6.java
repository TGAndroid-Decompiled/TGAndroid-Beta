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
public final class rq6 implements vq6, zx, lv2, n37, nd, mg7, bc9, rf3, h03, NativeLifecycleLock.NativeCallable, NativeLifecycleLock.NativePointerCallable, NativeLifecycleLock.NativeRunnable, afb {
    public final byte a;
    public final Object b;
    public final Object c;

    public rq6(NotificationsCustomSettingsActivity notificationsCustomSettingsActivity, Context context) {
        this.a = (byte) 10;
        this.c = notificationsCustomSettingsActivity;
        this.b = context;
    }

    @Override
    public final int a(Object obj) {
        Context context = (Context) this.b;
        er4 er4Var = (er4) this.c;
        nq6 nq6Var = (nq6) obj;
        String str = nq6Var.b;
        if ((!str.equals(er4Var.t) && !str.equals(wq6.c(er4Var))) || !nq6Var.c(context, er4Var, false) || !nq6Var.d(er4Var)) {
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
                q37 q37Var = (q37) obj3;
                a8c a8cVar = (a8c) obj2;
                ul8 ul8Var = (ul8) obj;
                os5 os5Var = a8cVar.H;
                if (!os5Var.isEmpty()) {
                    z7c c = a8cVar.a().c();
                    vfc n = os5Var.values().n();
                    while (n.hasNext()) {
                        x7c x7cVar = (x7c) n.next();
                        r7c r7cVar = (r7c) q37Var.d.n.get(x7cVar.a.b);
                        if (r7cVar != null && x7cVar.a.a == r7cVar.a) {
                            c.a(new x7c(r7cVar, x7cVar.b));
                        } else {
                            c.a(x7cVar);
                        }
                    }
                    a8cVar = c.b();
                }
                ul8Var.M(a8cVar);
                return;
            case 3:
                q37 q37Var2 = (q37) obj3;
                Surface surface = (Surface) obj2;
                ul8 ul8Var2 = (ul8) obj;
                ((w17) q37Var2.a.get()).getClass();
                if (surface == null) {
                    ul8Var2.Q(null);
                    q37Var2.n = null;
                    return;
                }
                o37 o37Var = new o37(surface);
                q37Var2.n = o37Var;
                ul8Var2.Q(o37Var);
                return;
            case 4:
            case 5:
            default:
                xp xpVar = (xp) obj3;
                ((x37) obj).j(xpVar.b, (t37) xpVar.c, (hx6) obj2);
                return;
            case 6:
                u07 u07Var = (u07) obj2;
                ul8 ul8Var3 = (ul8) obj;
                w17 w17Var = (w17) ((q37) obj3).a.get();
                if (w17Var != null && !w17Var.i()) {
                    yr5 c2 = due.c(Boolean.TRUE);
                    s17 s17Var = new s17(w17Var, u07Var, false);
                    c2.b(new qv4(c2, s17Var, (byte) 0), new gg2(w17Var, (byte) 3));
                    return;
                }
                return;
        }
    }

    @Override
    public final wb6 apply(Object obj) {
        s07 s07Var = (s07) obj;
        ((w17) this.b).s((u07) this.c, s07Var);
        return due.c(s07Var);
    }

    @Override
    public final boolean b(TLRPC.TL_error tL_error) {
        mv2 mv2Var = (mv2) this.b;
        TLRPC.User user = (TLRPC.User) this.c;
        if (mv2Var != null) {
            mv2Var.accept(user);
        }
        if (tL_error != null && "USER_PRIVACY_RESTRICTED".equals(tL_error.text)) {
            return false;
        }
        return true;
    }

    @Override
    public final void c(qfb qfbVar, boolean z, boolean z2, boolean z3, boolean z4, TLRPC.InputPeer inputPeer, int i, ieb iebVar, jcb jcbVar) {
        boolean z5;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 27:
                ob8 ob8Var = (ob8) obj2;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) obj;
                TL_stories.TL_stories_editStory tL_stories_editStory = new TL_stories.TL_stories_editStory();
                tL_stories_editStory.peer = ah7.s1(ob8Var.w2).j1(storyItem.dialogId);
                tL_stories_editStory.id = storyItem.id;
                tL_stories_editStory.flags |= 4;
                tL_stories_editStory.privacy_rules = qfbVar.b;
                ConnectionsManager.getInstance(ob8Var.w2).sendRequest(tL_stories_editStory, new zu0(ob8Var, iebVar, storyItem, qfbVar, (byte) 14));
                return;
            default:
                ib8 ib8Var = (ib8) obj2;
                sfb sfbVar = (sfb) obj;
                ob8 ob8Var2 = ib8Var.x;
                nb8 nb8Var = ob8Var2.I1;
                TL_stories.StoryItem storyItem2 = nb8Var.a;
                if (storyItem2 != null && storyItem2.pinned) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (z5 != z3) {
                    ah7.s1(ob8Var2.w2).O1().r0(ob8Var2.v1, ob8Var2.p1, z3, null);
                }
                TL_stories.StoryItem storyItem3 = nb8Var.a;
                if (storyItem3 != null) {
                    TLRPC.MessageMedia messageMedia = storyItem3.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        TL_phone.toggleGroupCallSettings togglegroupcallsettings = new TL_phone.toggleGroupCallSettings();
                        togglegroupcallsettings.call = inputGroupCall;
                        togglegroupcallsettings.messages_enabled = Boolean.valueOf(z);
                        togglegroupcallsettings.send_paid_messages_stars = Long.valueOf(i);
                        ConnectionsManager.getInstance(ob8Var2.w2).sendRequest(togglegroupcallsettings, new rp7(ib8Var, sfbVar, (byte) 7));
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
    public final boolean f0(View view) {
        return false;
    }

    @Override
    public final void h(float f, float f2, int i, View view) {
        ((NotificationsCustomSettingsActivity) this.c).k0((Context) this.b, view, i, f, f2);
    }

    @Override
    public final void i(f29 f29Var) {
        ((rf3) this.b).i(f29Var);
        ((rf3) this.c).i(f29Var);
    }

    @Override
    public final void k(e03 e03Var) {
        b68 b68Var = (b68) this.b;
        int intValue = ((Integer) ((View) this.c).getTag()).intValue();
        EditTextBoldCursor editTextBoldCursor = b68Var.Z[intValue];
        String str = e03Var.d;
        if (intValue == 5) {
            b68Var.s = str;
        } else {
            b68Var.w = str;
        }
        editTextBoldCursor.setText(e03Var.a);
    }

    @Override
    public final Object l(w17 w17Var, u07 u07Var, int i) {
        byte b = this.a;
        Object obj = this.c;
        n37 n37Var = (n37) this.b;
        switch (b) {
            case 4:
                c37 c37Var = (c37) obj;
                if (w17Var.i()) {
                    return due.c(new tfa(-100));
                }
                return hic.h0((wb6) n37Var.l(w17Var, u07Var, i), new cw2(w17Var, u07Var, c37Var, (byte) 16));
            default:
                l37 l37Var = (l37) obj;
                if (w17Var.i()) {
                    return due.c(new tfa(-100));
                }
                return hic.h0((wb6) n37Var.l(w17Var, u07Var, i), new cw2(w17Var, u07Var, l37Var, (byte) 17));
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
                ((q57) obj2).Q();
                return;
            case 9:
            case 10:
            case 11:
            case 14:
            default:
                ib8 ib8Var = (ib8) obj2;
                yd6 yd6Var = ((hib) obj).B0;
                if (yd6Var != null) {
                    if (!yd6Var.w) {
                        TL_phone.discardGroupCall discardgroupcall = new TL_phone.discardGroupCall();
                        discardgroupcall.call = yd6Var.f;
                        ConnectionsManager.getInstance(yd6Var.e).sendRequest(discardgroupcall, new vd6(yd6Var, (byte) 2));
                        yd6Var.h();
                        return;
                    }
                    return;
                }
                ib8Var.x.w0();
                return;
            case 12:
                b68 b68Var = (b68) obj2;
                boolean[] zArr = (boolean[]) obj;
                if (!b68Var.w0) {
                    b68Var.t1.clear();
                }
                b68Var.u1.clear();
                i58 i58Var = b68Var.C1;
                i58Var.d.c1(b68Var.F, b68Var.G, b68Var.H, zArr[0], null, null, i58Var.b);
                b68Var.finishFragment();
                return;
            case 13:
                int[] iArr = ((b68) obj2).y;
                iArr[2] = 0;
                iArr[1] = 0;
                iArr[0] = 0;
                ((EditTextBoldCursor) obj).setText(qf6.M0(2131747208, null));
                return;
            case 15:
                ((b68) obj2).u1((TLRPC.TL_auth_passwordRecovery) obj);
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

    public rq6(Object obj, Object obj2, byte b) {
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
    public final void J(View view, float f, float f2) {
    }
}
